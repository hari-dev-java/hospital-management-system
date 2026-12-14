package com.bhn.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.bhn.entity.DoctorEntity;
import com.bhn.errors.DoctorNotFoundException;
import com.bhn.repository.IDoctorRepository;
import com.bhn.vo.DoctorVo;

@Service
public class DoctorMgmtServiceImpl implements IDoctorMgmtService {
	
	@Autowired
	private IDoctorRepository doctorRepo;
	
	
	@Override
	public String registerDoctor(DoctorVo vo) {
//		convert DoctorVo to DoctorEntity
		DoctorEntity entity=new DoctorEntity();
		BeanUtils.copyProperties(vo, entity);
		entity.setCreatedBy(System.getProperty("user.name"));
//		register Doctor
		int idVal=doctorRepo.save(entity).getDid();
		return "Doctor object is saved with the ID Value: " + idVal;
	}

	@Override
	public List<DoctorVo> showAllDoctors() {
		List<DoctorEntity> listEntities=doctorRepo.findAll();
//		convert ListEntity to ListVo
		List<DoctorVo> listVo=new ArrayList<DoctorVo>();
		listEntities.forEach(entity->{
			DoctorVo vo=new DoctorVo();
			BeanUtils.copyProperties(entity, vo);
//			calculate final fee
			if(vo.getFee()<1000.0) 
				vo.setDiscount(10.0);
			
			else 
				vo.setDiscount(20.0);
			vo.setNetFee(vo.getFee()-(vo.getFee()*vo.getDiscount()/100.0f)); 
			listVo.add(vo);
		});
		return listVo;
	}

	@Override
	public DoctorVo showDoctorById(int id) {
//		load the object
		DoctorEntity entity=doctorRepo.findById(id).orElseThrow(()->new DoctorNotFoundException("Invalid Doctor ID"));
		//		convert Entity to Vo
		DoctorVo vo=new DoctorVo();
		BeanUtils.copyProperties(entity, vo);
		
		return vo;
	}

	@Override
	public String upadateDoctor(DoctorVo vo) {
//		Load the object
		doctorRepo.findById(vo.getDid()).orElseThrow(()->new DoctorNotFoundException("Invalid Doctor ID"));
//		load the object
		DoctorEntity entity=doctorRepo.findById(vo.getDid()).orElseThrow(()->new DoctorNotFoundException("Invalid Doctor ID"));
//		convert Vo to Entity object
		BeanUtils.copyProperties(vo, entity);
//		update the object
		doctorRepo.save(entity);
		
		return "Doctor details updated successfully";
	}

	@Override
	public String deleteDoctorById(int id) {
//		load the object
		DoctorEntity entity=doctorRepo.findById(id).orElseThrow(()->new DoctorNotFoundException("Invalid Doctor ID"));
		//		delete the object
		doctorRepo.deleteById(id);
		return "Doctor details deleted successfully";
	}

}
