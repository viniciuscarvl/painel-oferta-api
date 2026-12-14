package br.com.painelofertas.infrastructure.security;

import br.com.painelofertas.application.port.GeradorToken;
import br.com.painelofertas.application.port.TokenAcesso;
import br.com.painelofertas.domain.usuario.Usuario;
import lombok.RequiredArgsConstructor;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Component;

import java.time.Clock;
import java.time.Duration;
import java.time.Instant;

@Component
@RequiredArgsConstructor
public class JwtGeradorToken implements GeradorToken {

    private static final String EMISSOR = "painel-oferta-api";

    private final JwtEncoder encoder;
    private final JwtProperties propriedades;
    private final Clock relogio;

    @Override
    public TokenAcesso gerar(Usuario usuario) {
        Instant agora = relogio.instant();
        Instant expiraEm = agora.plus(Duration.ofHours(propriedades.validadeHoras()));
        JwtClaimsSet.Builder claims = JwtClaimsSet.builder()
                .issuer(EMISSOR)
                .subject(String.valueOf(usuario.id()))
                .issuedAt(agora)
                .expiresAt(expiraEm)
                .claim("nome", usuario.nome())
                .claim("email", usuario.email())
                .claim("perfil", usuario.perfil().name());
        if (usuario.geresId() != null) {
            claims.claim("geresId", usuario.geresId());
        }
        JwsHeader cabecalho = JwsHeader.with(MacAlgorithm.HS256).build();
        String token = encoder.encode(JwtEncoderParameters.from(cabecalho, claims.build())).getTokenValue();
        return new TokenAcesso(token, expiraEm, usuario);
    }
}
