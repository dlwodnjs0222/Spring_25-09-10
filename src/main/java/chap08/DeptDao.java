package chap08;

import javax.sql.DataSource;

import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Component;

@Component
public class DeptDao {

	private JdbcTemplate jdbcTemplate;
	
	public DeptDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	public Dept selectBynum(int deptno) {
		return jdbcTemplate.queryForObject("select * from dept where deptno = ?", 
				new BeanPropertyRowMapper<>(Dept.class), deptno);
	}
	
	public void insert(Dept dept) {
		jdbcTemplate.update("insert into dept (deptno, dname, loc) values (?, ?, ?)", 
				dept.getDeptno(), dept.getDname(), dept.getLoc());
	}
}
