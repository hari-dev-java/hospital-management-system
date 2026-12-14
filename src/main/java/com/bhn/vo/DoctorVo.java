package com.bhn.vo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import lombok.RequiredArgsConstructor;
@Data
@NoArgsConstructor
@AllArgsConstructor
@RequiredArgsConstructor
public class DoctorVo {
	private int did;
	@NonNull
	private String name;
	@NonNull
	private String addrs;
	@NonNull
	private Double fee;
	private Double discount;
	private Double netFee;

}
