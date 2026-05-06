#version 150 core

uniform sampler2D DiffuseSampler;
uniform float Strength;
uniform vec2 ShakeOffset;
in vec2 texCoord;
out vec4 fragColor;
void main() {
    vec2 uv = texCoord + ShakeOffset;
    vec2 centered_uv = uv * 2.0 - 1.0;
    float r = length(centered_uv);
    if (r > 0.0001) {
        float r_new = pow(r, Strength);
        vec2 dir = normalize(centered_uv);
        centered_uv = dir * r_new;
    }
    vec2 final_uv = (centered_uv + 1.0) / 2.0;
    if (final_uv.x < 0.0 || final_uv.x > 1.0 || final_uv.y < 0.0 || final_uv.y > 1.0) {
        discard;
    }
    fragColor = texture(DiffuseSampler, final_uv);
}