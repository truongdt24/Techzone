package vn.com.techzone.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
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
public class RegisterService {
	@Autowired
	private ModelMapper mapper;
	
//	@Autowired
//	private BCryptPasswordEncoder getPasswordEncoder;
	
	@Autowired
	private AccountRepository accountRepository;
	
	@Autowired
	private AuthorityRepository authorityRepository;
	
	@Autowired
	private RoleRepository roleRepository;
	
	public AccountDTO converAccountDTO(Accounts accounts) {
		return mapper.map(accounts, AccountDTO.class);
	}

//	public List<AccountDTO> add(Accounts accounts) {
//		Optional<Accounts> optional = accountRepository.findById(accounts.getUsername());
//		if(optional.isPresent()) throw new RuntimeException("Username already exists!");
//
//		accounts.setPassword(getPasswordEncoder.encode(accounts.getPassword()));
//		accountRepository.save(accounts);
//
//		Optional<Roles> roleOptional = roleRepository.findById("USER");
//	    if (!roleOptional.isPresent()) throw new RuntimeException("Role not found!");
//
//		Roles roles = roleOptional.get();
//		Authorities authorities = new Authorities();
//
//		authorities.setAccounts(accounts);
//		authorities.setRoles(roles);
//		authorityRepository.save(authorities);
//
//		return accountRepository.findAll().stream()
//				.map(this::converAccountDTO)
//				.collect(Collectors.toList());
//	}
}
