package chap08;

//import java.time.LocalDateTime;

import org.springframework.context.annotation.AnnotationConfigApplicationContext;

public class Main {

	public static void main(String[] args) {
		AnnotationConfigApplicationContext ctx = 
				new AnnotationConfigApplicationContext(AppCtx.class);
		
//		MemberDao memberDao = ctx.getBean(MemberDao.class);
//		Member member = new Member(null, "heavy@tf2.com", "3333", "haevy", LocalDateTime.now());
//		memberDao.insert3(member);
//		System.out.println("입력됨 " + member.getId());
//		System.out.println(memberDao.count("heavy@tf2.com"));
	
//		Member member = memberDao.selectByEmail1("heavy@tf2.com");
//		System.out.println(member);
		
//		for (Member member : memberDao.selectAll()) {
//			System.out.println(member);
//		}
	
		
//		DeptDao deptDao = ctx.getBean(DeptDao.class);
//		Dept dept = deptDao.selectBynum(50);
//		System.out.println(dept);
		
//		Dept dept = new Dept(50, "개발", "용인");
//		deptDao.insert(dept);
		
		
		ctx.close();
	}

}
