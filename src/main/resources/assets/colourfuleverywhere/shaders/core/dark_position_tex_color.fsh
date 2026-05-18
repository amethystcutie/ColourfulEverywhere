#version 150

uniform sampler2D Sampler0;
uniform vec4 ColorModulator;
uniform vec3 PerceptionScale;
uniform float DivideFactor;

in vec2 texCoord0;
in vec4 vertexColor;

out vec4 fragColor;

float sum(vec3 v);
void vanillaPreProcess();
void vanillaPostProcess();
void modMixin();

void main() {
    vec4 color = texture(Sampler0, texCoord0) * vertexColor;
    if (color.a == 0.0) {
        discard;
    }

    float maxCol = max(max(color.r, color.g), color.b);
    float minCol = min(min(color.r, color.g), color.b);
    float saturation = maxCol - minCol;

    float value = sum(color.rgb * PerceptionScale);

    if (saturation < 0.05) {
        color.rgb = mix(DarkColour, LightColour, value);
    }

    fragColor = color * ColorModulator;
}

float sum(vec3 v) {
    return v.r + v.g + v.b;
}
