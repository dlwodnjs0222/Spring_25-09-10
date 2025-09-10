package chap08;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

import org.apache.tomcat.jdbc.pool.DataSource;
import org.springframework.jdbc.core.BeanPropertyRowMapper;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.PreparedStatementCreator;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.jdbc.support.GeneratedKeyHolder;
import org.springframework.jdbc.support.KeyHolder;
import org.springframework.stereotype.Component;

@Component
public class MemberDao {
	
private JdbcTemplate jdbcTemplate;
	
	public MemberDao(DataSource dataSource) {
		jdbcTemplate = new JdbcTemplate(dataSource);
	}
	
	public int count(String email) {
		return jdbcTemplate.queryForObject("select count(*) from member where email = ?", Integer.class, email);
	}
	
	
	public Member selectByEmail1(String email) {
		return jdbcTemplate.queryForObject("select * from member where email = ?", 
				new BeanPropertyRowMapper<>(Member.class), email);
	}
	
	public Member selectByEmail2(String email) {
		List<Member> result = jdbcTemplate.query("select * from member where email = ?", 
				new RowMapper<Member>() {

					@Override
					public Member mapRow(ResultSet rs, int rowNum) throws SQLException {
						Member member = new Member(rs.getLong("id"), rs.getString("email"), 
								rs.getString("password"), rs.getString("name"),
								rs.getTimestamp("regdate").toLocalDateTime());
						return member;
					}
			
		}, email);
		return result.isEmpty() ? null : result.get(0);
	}
	
	public Member selectByEmail3(String email) {
		List<Member> result = jdbcTemplate.query("select * from member where email = ?", 
				(rs, rowNum) -> { 
					Member member = new Member(rs.getLong("id"), rs.getString("email"), 
							rs.getString("password"), rs.getString("name"),
							rs.getTimestamp("regdate").toLocalDateTime());
					return member;
				}, email);
		return result.isEmpty() ? null : result.get(0);
	}
	
	public List<Member> selectAll() {
		return jdbcTemplate.query("select * from member", 
				(rs, rowNum) -> { 
					Member member = new Member(rs.getLong("id"), rs.getString("email"), 
							rs.getString("password"), rs.getString("name"),
							null);
					return member;
				});
	}
	
	public void insert(Member member) {
		jdbcTemplate.update(
			"insert into member (email, name, password, regdate) values (?, ?, ?, ?)",
			member.getEmail(), member.getName(), member.getPassword(), member.getRegdate()
		);
	}
	
	public void insert2(Member member) {
		KeyHolder keyHandler = new GeneratedKeyHolder();
		jdbcTemplate.update(new PreparedStatementCreator() {

			@Override
			public PreparedStatement createPreparedStatement(Connection con) throws SQLException {
				PreparedStatement pstmt = 
						con.prepareStatement("insert into member (email, name, password, regdate) "
								+ "values (?, ?, ?, ?)", 
						new String[] {"id"});
				
				pstmt.setString(1, member.getEmail());
				pstmt.setString(2, member.getPassword());
				pstmt.setString(3, member.getName());
				pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegdate()));
				return pstmt;
			}
			
		}, keyHandler);
		Number keuValue = keyHandler.getKey();
		member.setId(keuValue.longValue());
	}
	
	public void insert3(Member member) {
		KeyHolder keyHandler = new GeneratedKeyHolder();
		jdbcTemplate.update((con) -> {
			PreparedStatement pstmt = 
					con.prepareStatement("insert into member (email, name, password, regdate) "
							+ "values (?, ?, ?, ?)", 
					new String[] {"id"});
			pstmt.setString(1, member.getEmail());
			pstmt.setString(2, member.getPassword());
			pstmt.setString(3, member.getName());
			pstmt.setTimestamp(4, Timestamp.valueOf(member.getRegdate()));
			return pstmt;
			
		}, keyHandler);
		Number keuValue = keyHandler.getKey();
		member.setId(keuValue.longValue());
	}
}
