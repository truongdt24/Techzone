package vn.com.techzone.config;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import vn.com.techzone.model.entity.Accounts;
import vn.com.techzone.service.AccountService;

import java.util.NoSuchElementException;
import java.util.stream.Collectors;

@Configuration
@EnableWebSecurity
public class SecurityConfig {
    @Autowired
    private AccountService accountService;

    @Bean
    public BCryptPasswordEncoder getPasswordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService() {
        return username -> {
            try {
                Accounts accounts = accountService.findByUsername(username);
                if (accounts == null) throw new UsernameNotFoundException("Tài khoản không tồn tại!");
                System.out.println(username);

                String password = accounts.getPassword();
                System.out.println(password);

                String[] roles = accounts.getAuthorities().stream()
                        .map(authority -> authority.getRoles().getName())
                        .collect(Collectors.toList())
                        .toArray(new String[0]);

                return User.withUsername(username)
                        .password(password)
                        .authorities(roles)
                        .build();
            } catch (NoSuchElementException e) {
                throw new UsernameNotFoundException(username + " not found!");
            }
        };
    }

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http.csrf(csrf -> csrf.disable())
            .cors(cors -> cors.disable());

        http.authorizeHttpRequests(authorize ->
                authorize
                        .requestMatchers("/admin/**").hasRole("ADMIN")
                        .requestMatchers("/cart/**", "/order/**", "/payment/**").hasRole("USER")
                        .anyRequest().permitAll()
        );

        http.formLogin(login ->
                login
                        .loginPage("/sign-in")
                        .loginProcessingUrl("/sign-in")
                        .defaultSuccessUrl("/sign-in/success", false)
                        .failureUrl("/sign-in/fail")
                        .usernameParameter("username")
                        .passwordParameter("password")
        );

        http.exceptionHandling(handling ->
                handling
                        .accessDeniedHandler((request, response, accessDeniedException) -> {
                            response.sendRedirect("/sign-in/unauthoried");
                        })
        );

        http.rememberMe(remember ->
                remember
                        .tokenValiditySeconds(86400)
        );

        http.logout(logout ->
                logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/logout/success")
                        .invalidateHttpSession(true)
                        .deleteCookies("JSESSIONID")
        );

        return http.build();
    }
}
