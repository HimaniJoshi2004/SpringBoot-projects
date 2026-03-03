package com.himaniproject.bankrest.repositories;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.himaniproject.bankrest.entities.Account;

@Repository
public interface AccountRepository extends JpaRepository<Account,Integer> {
	public List<Account>  findByAcctype(String type);
	

}
