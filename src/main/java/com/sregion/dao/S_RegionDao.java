package com.sregion.dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import com.sregion.connection.DataBaseConnection;
import com.sregion.modelo.S_Region;

public class S_RegionDao {

	public List<S_Region> getAllS_Region() {
		List<S_Region> regiones = new ArrayList<S_Region>();

		try {
			Connection connection = DataBaseConnection.getConnection();

			String sql = "SELECT ID, NAME FROM S_REGION";

			PreparedStatement ps = connection.prepareCall(sql);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				S_Region region = new S_Region();
				region.setId(rs.getInt("ID"));
				region.setName(rs.getString("NAME"));

				regiones.add(region);
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			e.printStackTrace();
		}
		return regiones;
	}

	public S_Region getS_RegionById(int id) {
		try {
			Connection connection = DataBaseConnection.getConnection();
			String sql = "SELECT ID, NAME FROM S_REGION WHERE ID = ?";

			PreparedStatement ps = connection.prepareCall(sql);
			ps.setInt(1, id);

			ResultSet rs = ps.executeQuery();

			while (rs.next()) {
				S_Region region = new S_Region();
				region.setId(rs.getInt("ID"));
				region.setName(rs.getString("NAME"));

				return region;
			}
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			e.printStackTrace();
		}
		return null;
	}
	
	public boolean insertS_Region(S_Region region) {
		try {
			Connection connection = DataBaseConnection.getConnection();
			String sql = "INSERT INTO S_REGION (ID,NAME) VALUES (?,?)";

			PreparedStatement ps = connection.prepareCall(sql);
			ps.setInt(1,region.getId());
			ps.setString(2, region.getName());
			
			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}

	public boolean updateS_Region(S_Region region) {
		try {
			Connection connection = DataBaseConnection.getConnection();
			String sql = "UPDATE S_REGION SET NAME = ? WHERE ID = ?";

			PreparedStatement ps = connection.prepareCall(sql);
			ps.setString(1, region.getName());
			ps.setInt(2,region.getId());
			
			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}


	public boolean deleteS_Region(int id) {
		try {
			Connection connection = DataBaseConnection.getConnection();
			String sql = "DELETE FROM S_REGION WHERE ID = ?";

			PreparedStatement ps = connection.prepareCall(sql);
			ps.setInt(1,id);
			
			return ps.executeUpdate() > 0;
		} catch (Exception e) {
			System.out.println("Exception:" + e.getMessage());
			e.printStackTrace();
		}
		return false;
	}
	
}