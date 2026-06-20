package com.healthcare_system.auth_service.controller;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "*", maxAge = 3600) // Allow cross-origin requests from any origin for 1 hour
@RestController // Indicate that this class is a REST controller
@RequestMapping("/api/test") // Base URL for test-related endpoints
public class TestController {

	/**
	 * Public endpoint that can be accessed without any authentication.
	 *
	 * @return A string message indicating public content.
	 */
	@GetMapping("/all") // Map GET requests to "/api/test/all"
	public String allAccess() {
		return "Public Content."; // Return a message accessible by anyone
	}

	/**
	 * Endpoint accessible only to users with USER, MODERATOR, or ADMIN roles.
	 *
	 * @return A string message indicating user content.
	 */
	@GetMapping("/patient") // Map GET requests to "/api/test/user"
	@PreAuthorize("hasRole('PATIENT')")
	public String patientAccess() {
		return "Patient Content."; // Return a message accessible by users with the required roles
	}

	/**
	 * Endpoint accessible only to users with the MODERATOR role.
	 *
	 * @return A string message indicating moderator board content.
	 */
	@GetMapping("/doctor") // Map GET requests to "/api/test/mod"
	@PreAuthorize("hasRole('DOCTOR')") // Require MODERATOR role
	public String doctorAccess() {
		return "Doctor Board."; // Return a message accessible by moderators
	}

	/**
	 * Endpoint accessible only to users with the ADMIN role.
	 *
	 * @return A string message indicating admin board content.
	 */
	@GetMapping("/admin") // Map GET requests to "/api/test/admin"
	@PreAuthorize("hasRole('ADMIN')") // Require ADMIN role
	public String adminAccess() {
		return "Admin Board."; // Return a message accessible by admins
	}
}
