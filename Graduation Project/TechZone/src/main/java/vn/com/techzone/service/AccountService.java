package vn.com.techzone.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import vn.com.techzone.model.dto.AccountDTO;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.model.entity.Authorities;
import vn.com.techzone.model.entity.Roles;
import vn.com.techzone.repository.AccountRepository;
import vn.com.techzone.repository.AuthorityRepository;
import vn.com.techzone.repository.RoleRepository;

@Service
public class AccountService {
	@Autowired
	private AccountRepository accountRepository;

	@Autowired
	private AuthorityRepository authorityRepository;

	@Autowired
	private RoleRepository roleRepository;
	
	public Accounts findByUsername(String username) {
		return accountRepository.findById(username).orElse(null);
	}
	
	public List<Accounts> findAll() {
		return accountRepository.findAll();
	}

	public Optional<Accounts> findById(String username) {
		return accountRepository.findById(username);
	}

	public void update(String username, String roleName) {
		Accounts accounts = accountRepository.findByUsername(username);

		if (accounts != null) {
			Roles role = roleRepository.findByName(roleName);

			if (role != null) {
				Authorities authority = authorityRepository.findByAccounts(accounts);

				if (authority != null) {
					authority.setRoles(role);
					authorityRepository.save(authority);
				} else {
					Authorities newAuthority = new Authorities();
					newAuthority.setAccounts(accounts);
					newAuthority.setRoles(role);
					authorityRepository.save(newAuthority);
				}
			}
		}
	}

	public void remove(String username, String loggedInUsername) {
		if (username.equals(loggedInUsername)) {
			throw new RuntimeException("Cannot delete the account while logged in.");
		}

		Accounts accounts = accountRepository.findByUsername(username);
		accountRepository.deleteById(username);
	}

	public void save(Accounts account) {
		accountRepository.save(account);
	}
}
