package com.sregion.service.soap;

import java.util.List;

import com.sregion.dao.S_RegionDao;
import com.sregion.modelo.S_Region;

import jakarta.jws.WebMethod;
import jakarta.jws.WebService;

@WebService
public class S_RegionServiceSoap {

	S_RegionDao dao = new S_RegionDao();
	
	@WebMethod
	public List<S_Region> getS_Regiones(){
		return dao.getAllS_Region();
	}
	@WebMethod
	public S_Region getS_RegionById(int id){
		return dao.getS_RegionById(id);
	}
	@WebMethod
	public String insertS_Region(int id, String name){
		S_Region region = new S_Region();
		region.setId(id);
		region.setName(name);
		
		boolean result = dao.insertS_Region(region);
		
		return result ? "INSERT OK:" : "INSERT ERROR";
	}
	@WebMethod
	public String updateS_Region(String name,int id){
		S_Region region = new S_Region();
		region.setId(id);
		region.setName(name);
		
		boolean result = dao.updateS_Region(region);
		
		return result ? "UPDATE OK:" : "UPDATE ERROR";
	}
	@WebMethod
	public String deleteS_RegionById(int id){
				
		boolean result = dao.deleteS_Region(id);
		
		return result ? "DELETE OK:" : "DELETE ERROR";
	}
		
}