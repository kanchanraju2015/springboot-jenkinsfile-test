package com.briz.springboot_jenkinsfile_test;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class JenkinsController
{
@RequestMapping("/jenkins")
public String jenkins()
{
	return "this is jenkinsfile test";
}
}
