package com.bhn.service;

import java.util.List;

import com.bhn.vo.DoctorVo;

public interface IDoctorMgmtService {
	public String registerDoctor(DoctorVo vo);
	public List<DoctorVo> showAllDoctors();
	public DoctorVo showDoctorById(int id);
	public String upadateDoctor(DoctorVo vo);
	public String deleteDoctorById(int id);
	

}
