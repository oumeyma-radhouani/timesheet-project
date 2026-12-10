package tn.esprit.spring.services;

import java.util.ArrayList;
import java.util.List;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

import tn.esprit.spring.entities.User;
import tn.esprit.spring.repository.UserRepository;

@Service
public class UserServiceImpl implements IUserService {

	private static final Logger l = LogManager.getLogger(UserServiceImpl.class);

	private final UserRepository userRepository;

	public UserServiceImpl(UserRepository userRepository) {
		this.userRepository = userRepository;
	}

	@Override
	public List<User> retrieveAllUsers() {
		l.info("In retrieveAllUsers()");
		List<User> users = new ArrayList<>();
		userRepository.findAll().forEach(users::add);
		l.info("Out of retrieveAllUsers()");
		return users;
	}

	@Override
	public User addUser(User u) {
		User utilisateur = null;
		try {
			l.info("In addUser()");
			utilisateur = userRepository.save(u);
			l.info("Out of addUser()");
		} catch (Exception e) {
			l.error("error in addUser() : {}", e.getMessage(), e);
		}
		return utilisateur;
	}

	@Override
	public User updateUser(User u) {
		User userUpdated = null;
		try {
			l.info("In updateUser()");
			userUpdated = userRepository.save(u);
			l.info("Out of updateUser()");
		} catch (Exception e) {
			l.error("error in updateUser() : {}", e.getMessage(), e);
		}
		return userUpdated;
	}

	@Override
	public void deleteUser(String id) {
		try {
			l.info("In deleteUser()");
			userRepository.deleteById(Long.parseLong(id));
			l.info("Out of deleteUser()");
		} catch (Exception e) {
			l.error("error in deleteUser() : {}", e.getMessage(), e);
		}
	}

	@Override
	public User retrieveUser(String id) {
		User u = null;
		try {
			l.info("In retrieveUser()");
			u = userRepository.findById(Long.parseLong(id)).orElse(null);
			l.info("Out of retrieveUser()");
		} catch (Exception e) {
			l.error("error in retrieveUser() : {}", e.getMessage(), e);
		}
		return u;
	}

}
