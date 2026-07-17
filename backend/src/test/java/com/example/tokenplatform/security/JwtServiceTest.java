package com.example.tokenplatform.security;
import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.*;
class JwtServiceTest {@Test void createsAndValidatesTypedTokens(){JwtService s=new JwtService("01234567890123456789012345678901",7200,604800);String token=s.access("admin","ADMIN");assertThat(s.parse(token).getSubject()).isEqualTo("admin");assertThat(s.parse(token).get("type",String.class)).isEqualTo("access");assertThatThrownBy(()->new JwtService("short",1,1)).isInstanceOf(IllegalArgumentException.class);}}

