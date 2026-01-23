package tn.tunisair.rh.security;

import org.springframework.security.core.authority.SimpleGrantedAuthority; // <-- NOUVEAU
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import tn.tunisair.rh.entity.Employe;
import tn.tunisair.rh.repository.EmployeRepository;

import java.util.Collections; // <-- NOUVEAU

@Service
public class UserDetailsServiceImpl implements UserDetailsService {

    private final EmployeRepository employeRepository;

    public UserDetailsServiceImpl(EmployeRepository employeRepository) {
        this.employeRepository = employeRepository;
    }

    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        // --- LIGNE DE DEBUG ---
        System.out.println("--- DÉBUT DE LA VÉRIFICATION ---");
        System.out.println("Email reçu de Postman : [" + email + "]");

        Employe employe = employeRepository.findByEmail(email)
                .orElseThrow(() -> {
                    System.out.println("RÉSULTAT : Email non trouvé dans MariaDB !");
                    return new UsernameNotFoundException("Email non trouvé : " + email);
                });

        System.out.println("RÉSULTAT : Utilisateur trouvé !");
        System.out.println("Mot de passe en base (Hash) : " + employe.getMotDePasse());

        return new User(
                employe.getEmail(),
                employe.getMotDePasse(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + employe.getRole()))
        );
    }
}