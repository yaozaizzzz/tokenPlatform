package com.example.tokenplatform.apikey;
import com.example.tokenplatform.apikey.service.ApiKeyCrypto;import org.junit.jupiter.api.Test;import static org.assertj.core.api.Assertions.*;
class ApiKeyCryptoTest {@Test void generatesHashesAndMasksWithoutLeakingSecret(){ApiKeyCrypto c=new ApiKeyCrypto();String a=c.generate(),b=c.generate();assertThat(a).startsWith("sk-tp-").isNotEqualTo(b);assertThat(c.hash(a)).hasSize(64).doesNotContain(a);assertThat(c.mask(a)).startsWith("sk-tp-").endsWith(a.substring(a.length()-4)).doesNotContain(a);}}

