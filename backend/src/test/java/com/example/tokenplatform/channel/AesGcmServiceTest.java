package com.example.tokenplatform.channel;
import com.example.tokenplatform.channel.service.AesGcmService;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.*;
class AesGcmServiceTest {@Test void encryptsWithRandomIvAndAuthenticates(){AesGcmService s=new AesGcmService("a-32-byte-or-longer-master-secret!!");String a=s.encrypt("sk-provider-secret"),b=s.encrypt("sk-provider-secret");assertThat(a).isNotEqualTo(b).doesNotContain("sk-provider-secret");assertThat(s.decrypt(a)).isEqualTo("sk-provider-secret");}}

