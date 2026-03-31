package com.ecolink.api.controller;

import com.ecolink.api.dto.EcoPointListItemDTO;
import com.ecolink.api.repository.EcoPointRepository;
import com.ecolink.api.service.EcoPointService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class EcopointController {

	@Autowired
	private EcoPointService ecoPointService;

	public EcopointController(EcoPointService ecoPointService) {
		this.ecoPointService = ecoPointService;
	}

	@GetMapping("/test")
	public String test() {
		return "API is running";
	}

	@GetMapping("/ecopoints")
	public ResponseEntity<?> getEcoPoints(
			@RequestParam(required = false) Double lat,
			@RequestParam(required = false) Double lng,
			@RequestParam(defaultValue = "1") int page,
			@RequestParam(defaultValue = "10") int limit) {

		if (page < 1 || limit < 1 || limit > 50) {
			return ResponseEntity.badRequest().body(Map.of(
					"success", false,
					"message", "Invalid pagination parameters"
			));
		}

		Page<EcoPointListItemDTO> result = ecoPointService.getEcoPoints(lat, lng, page, limit);

		return ResponseEntity.ok(Map.of(
				"success", true,
				"data", result.getContent(),
				"pagination", Map.of(
						"page", page,
						"limit", limit,
						"total", result.getTotalElements(),
						"totalPages", result.getTotalPages()
				)
		));
	}

	@PostMapping("/images")
	public ResponseEntity<?> handleImageUpload(@RequestParam("file") MultipartFile file) {
		String filename = file.getOriginalFilename();

		//return 201 med image object
	};

	/*
	Response returns HTTP 201 with created image object (including image ID)
Image is created with status isPublished: false by default (draft)
Maximum image file size: 10MB
Image optimization: auto-resize to 3 resolutions (thumbnail: 200px, medium: 600px, large: 1200px)
alt_text field required (accessibility)
title field required; description and caption optional
Image dimensions extracted automatically
*/

}
