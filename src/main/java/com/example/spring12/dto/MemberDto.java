package com.example.spring12.dto;

import lombok.Data;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.NoArgsConstructor;

@Builder 
@NoArgsConstructor 
@AllArgsConstructor
@Data
public class MemberDto {
	private int num;
	private String name;
	private String addr;
}
