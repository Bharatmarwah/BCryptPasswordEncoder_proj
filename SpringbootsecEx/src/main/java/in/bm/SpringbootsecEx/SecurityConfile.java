package in.bm.SpringbootsecEx;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.authentication.dao.DaoAuthenticationProvider;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.NoOpPasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

@Configuration  // Marks this as a Spring configuration class
@EnableWebSecurity // Enables Spring Security in the project
public class SecurityConfile {

    // Injecting our custom UserDetailsService (we will implement this to fetch users from DB)
    @Autowired
    private UserDetailsService userDetailsService;

    /**
     * Defines the security filter chain (the core Spring Security config).
     * This method tells Spring Security how requests should be secured.
     */
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        http
                // Disable CSRF (Cross-Site Request Forgery protection)
                // We disable it when working with APIs (like Postman testing).
                .csrf(csrf -> csrf.disable())

                // Authorize all HTTP requests
                // For now, we require every request to be authenticated.
                .authorizeHttpRequests(request -> request
                        .anyRequest().authenticated()
                )

                // Enable **Basic Authentication**
                // This is the popup in Postman where you give username + password
                .httpBasic(Customizer.withDefaults())

                // Enable logout functionality (default /logout endpoint)
                .logout(Customizer.withDefaults());

                // Make sessions **stateless**
                // Useful for APIs so that every request must contain credentials
//                .sessionManagement(session ->
//                        session.sessionCreationPolicy(SessionCreationPolicy.STATELESS)
//                );

        return http.build();
    }

    /**
     * Custom Authentication Provider
     * This connects Spring Security with our UserDetailsService
     * and tells it how to check the password.
     */
    @Bean
    public AuthenticationProvider authenticationProvider() {
        DaoAuthenticationProvider provider = new DaoAuthenticationProvider();
        provider.setPasswordEncoder(new BCryptPasswordEncoder(12));
        provider.setUserDetailsService(userDetailsService);

        return provider;
    }

    /* ==============================
       OPTIONAL: In-Memory Users Example
       ==============================
       If you don't want to connect DB and just test,
       you can use in-memory users like this:

       @Bean
       public UserDetailsService userDetailsService() {
           UserDetails u1 = User
                   .withDefaultPasswordEncoder()
                   .username("punnu")
                   .password("punnu123")
                   .roles("USER")
                   .build();

           UserDetails u2 = User
                   .withDefaultPasswordEncoder()
                   .username("hello")
                   .password("hello123")
                   .roles("ADMIN")
                   .build();

           return new InMemoryUserDetailsManager(u1, u2);
       }
     */
}
