package no.nav.foreldrepenger.fpformidling.integrasjon.dokgen.dto.felles;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class ÅrsakTest {

    @Test
    void gradert_overføring_ved_aleneomsorg_er_graderingsårsak() {
        var årsak = Årsak.of("2040");

        assertThat(årsak.erGraderingÅrsak()).isTrue();
        assertThat(årsak.erOverføring()).isFalse();
        assertThat(Årsak.erRegnetSomLike(årsak, Årsak.of("2031"))).isTrue();
    }
}
