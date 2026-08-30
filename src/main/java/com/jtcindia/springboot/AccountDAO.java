package com.jtcindia.springboot;

import java.util.*;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AccountDAO extends JpaRepository<Account, Integer> {
	public List<Account> getAccountsByCity(String city);
	
	public List<Account> getAccountsByBcode(String bcode);
}
