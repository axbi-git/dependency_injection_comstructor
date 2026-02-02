package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;



@Component
public class student {
	laptop ref;
	void study() {
		System.out.println("Student is playing");
	}
	void uselap() {
		ref.lap();
	}
	@Autowired
	public student(laptop ref) {
		this.ref = ref;
	}
}
