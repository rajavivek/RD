package com.example.secy.configs;


import org.springframework.boot.autoconfigure.security.SecurityProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.http.SessionCreationPolicy;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
public class SecConfig {

    @Bean
    UserDetailsService ss(){
        UserDetails aa = User.withUsername("aa")
                .password("{noop}1234")
                .roles("USER")
                .build();

        UserDetails aa2 = User.withUsername("aa2")
//                .passwordEncoder(p -> new BCryptPasswordEncoder().encode(p))
                .password(new BCryptPasswordEncoder().encode("12345"))
                .build();

        UserDetails admin = User.withUsername("admin1")
                .password("{noop}12345")
                .roles("ADMIN")
                .build();
        System.out.println(aa);


//        PasswordEncoder

        return new InMemoryUserDetailsManager(aa,admin,aa2);

    }

//    @Bean
//    PasswordEncoder pwd(){
//        System.out.println("asdasd");
//        return new BCryptPasswordEncoder();
//    }

    @Bean
    SecurityFilterChain sfc (HttpSecurity http) throws Exception{
        http.authorizeHttpRequests( req -> req
                .requestMatchers("/ui").hasAnyRole("USER")
                        .requestMatchers("/ui2").hasRole("ADMIN")
                .anyRequest().authenticated())

                .sessionManagement(sess -> sess.
                    sessionCreationPolicy(SessionCreationPolicy.STATELESS))
                .csrf(c -> c.disable())
                .httpBasic(Customizer.withDefaults());

//        http.authorizeHttpRequests(req -> req
//                .requestMatchers("/ui2").hasAnyRole("ADMIN")
//                .anyRequest().authenticated())
//                .httpBasic(Customizer.withDefaults());

        return http.build();
    }

}
