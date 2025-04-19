package com.example.guia_turistico_api.controller;

import java.util.Map;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/userInfo")
@CrossOrigin
public class UserController {

	@GetMapping
	public Map<String, Object> user(@AuthenticationPrincipal OAuth2User principal)	{
		return principal.getAttributes();
	}

}
