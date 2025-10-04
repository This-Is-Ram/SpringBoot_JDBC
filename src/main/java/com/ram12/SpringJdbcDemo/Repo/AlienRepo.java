package com.ram12.SpringJdbcDemo.Repo;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.lang.Nullable;
import org.springframework.stereotype.Repository;

import com.ram12.SpringJdbcDemo.model.Alien;

@Repository
public class AlienRepo {
	
	private JdbcTemplate temp;

	public JdbcTemplate getTemp() {
		return temp;
	}
	@Autowired
	public void setTemp(JdbcTemplate temp) {
		this.temp = temp;
	}


	public void save(Alien alien) {
		String sql="insert into alien(id,name,tech) values(?,?,?)";
		int rows =temp.update(sql,alien.getId(),alien.getName(),alien.getTech());
		System.out.println(rows + "row/s effected");
	}
	
	public List<Alien> findAll(){
		String sql = "select * from alien";
		RowMapper<Alien> mapper =( rs, rowNum) ->{
				Alien a = new Alien();
				a.setId(rs.getInt(1));
				a.setName(rs.getString(2));
				a.setTech(rs.getString(3));
				return a;
			
		};
		List<Alien>aliens= temp.query(sql, mapper);
		return aliens;
		
	}
}
