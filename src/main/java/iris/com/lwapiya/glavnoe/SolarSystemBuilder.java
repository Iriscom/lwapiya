package iris.com.lwapiya.glavnoe;

import iris.com.lwapiya.glavnoe.Planet;
import net.minecraft.resources.ResourceLocation;
import org.joml.Vector3f;
import java.util.ArrayList;
import java.util.List;

public class SolarSystemBuilder {
    public static Planet createSun(float[][] uv) {
        return new Planet("☀️ Солнце", new Vector3f(0, 0, 0), new Vector3f(3.0f, 3.0f, 3.0f),
                new ResourceLocation("lwapiya", "textures/cube_atlas.png"), uv, 1.0f);
    }
    public static List<Planet> createPlanets(float[][] puv, float[][] muv) {
        List<Planet> planets = new ArrayList<>();
        planets.add(new Planet("🪨 Меркурий", new Vector3f(0, 0, 0), new Vector3f(0.4f, 0.4f, 0.4f),
                new ResourceLocation("lwapiya", "textures/merkuru.png"), puv, 5.0f, 0.948f, 0.1f, 58.6f, 0.3f, MoonListProvider.getMercuryMoons()));
        planets.add(new Planet("🪨 Венера", new Vector3f(0, 0, 0), new Vector3f(0.5f, 0.5f, 0.5f),
                new ResourceLocation("lwapiya", "textures/venera.png"), puv, 7.5f, 0.70f, 0.2f, 243.0f, 0.4f, MoonListProvider.getVenusMoons()));
        planets.add(new Planet("🌍 Земля", new Vector3f(0, 0, 0), new Vector3f(0.55f, 0.55f, 0.55f),
                new ResourceLocation("lwapiya", "textures/earth.png"), puv, 10.0f, 0.20f, 0.0f, 1.0f, 0.5f, MoonListProvider.getEarthMoons(muv)));
        planets.add(new Planet("🪨 Марс", new Vector3f(0, 0, 0), new Vector3f(0.48f, 0.48f, 0.48f),
                new ResourceLocation("lwapiya", "textures/mars.png"), puv, 12.5f, 0.106f, 0.3f, 1.03f, 0.44f, MoonListProvider.getMarsMoons(muv)));
        planets.add(new Planet("🪐 Юпитер", new Vector3f(0, 0, 0), new Vector3f(1.2f, 1.2f, 1.2f),
                new ResourceLocation("lwapiya", "textures/jupiter.png"), puv, 18.0f, 0.0168f, 0.5f, 0.41f, 0.9f, MoonListProvider.getJupiterMoons(muv)));
        planets.add(new Planet("🪐 Сатурн", new Vector3f(0, 0, 0), new Vector3f(1.0f, 1.0f, 1.0f),
                new ResourceLocation("lwapiya", "textures/saturn.png"), puv, 23.0f, 0.0068f, 0.7f, 0.44f, 0.85f, MoonListProvider.getSaturnMoons(muv)));
        planets.add(new Planet("🪐 Уран", new Vector3f(0, 0, 0), new Vector3f(0.8f, 0.8f, 0.8f),
                new ResourceLocation("lwapiya", "textures/uran228.png"), puv, 28.0f, 0.0024f, 1.0f, 0.72f, 0.7f, MoonListProvider.getUranusMoons(muv)));
        planets.add(new Planet("🪐 Нептун", new Vector3f(0, 0, 0), new Vector3f(0.78f, 0.78f, 0.78f),
                new ResourceLocation("lwapiya", "textures/neptune.png"), puv, 33.0f, 0.0012f, 0.9f, 0.67f, 0.68f, MoonListProvider.getNeptuneMoons(muv)));
        planets.add(new Planet("🌑 Плутон", new Vector3f(0, 0, 0), new Vector3f(0.25f, 0.25f, 0.25f),
                new ResourceLocation("lwapiya", "textures/pluton.png"), puv, 38.0f, 0.0008f, 1.5f, 6.39f, 0.22f, MoonListProvider.getPlutoMoons(muv)));
        return planets;
    }
}