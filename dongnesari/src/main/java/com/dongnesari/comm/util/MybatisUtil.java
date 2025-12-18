package com.dongnesari.comm.util;

import java.io.Reader;
import java.nio.charset.Charset;

import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

public class MybatisUtil {
	
	private static SqlSessionFactory sessionFactory;

	

	static {
		try {
			Charset charset = Charset.forName("UTF-8");
			Resources.setCharset(charset);

			Reader rd = Resources.getResourceAsReader("config/mybatis-oracle-config.xml");

			sessionFactory = new SqlSessionFactoryBuilder().build(rd);
			System.out.println("✅ MyBatis SqlSessionFactory 생성 완료");

			rd.close();
		} catch (Exception ex) {
			System.out.println("❌ MyBatis 설정 로딩 실패");
			ex.printStackTrace();
		}
	}

	/**
	 * SqlSession 객체 (수동 커밋)
	 * @return SqlSession 객체
	 */
	public static SqlSession getInstance() {
		return sessionFactory.openSession();
	}

	/**
	 * SqlSession 객체 (오토 커밋 여부 지정)
	 * @param autoCommit true면 자동 커밋
	 * @return SqlSession 객체
	 */
	public static SqlSession getSqlSession(boolean autoCommit) {
		return sessionFactory.openSession(autoCommit);
	}

	/**
	 * SqlSession 객체 (수동 커밋)
	 * @return SqlSession 객체
	 */
	public static SqlSession getSqlSession() {
		return getSqlSession(false);
	}

	/**
	 * SqlSessionFactory 반환
	 * @return SqlSessionFactory
	 */
	public static SqlSessionFactory getSqlSessionFactory() {
		return sessionFactory;
	}
}
