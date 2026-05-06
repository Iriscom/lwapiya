package iris.com.lwapiya.glavnoe;
import iris.com.lwapiya.glavnoe.Planet;
import net.minecraft.resources.ResourceLocation;
import java.util.ArrayList;
import java.util.List;
public class MoonListProvider {
    public static List<Planet.Moon> getMercuryMoons() {
        return new ArrayList<>();
    }
    public static List<Planet.Moon> getVenusMoons() {
        return new ArrayList<>();
    }
    public static List<Planet.Moon> getEarthMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🌙 Луна", 3.5f, 2.6f, 0.27f, new ResourceLocation("lwapiya", "textures/moon.png"), 27.3f, uv));
        return m;
    }
    public static List<Planet.Moon> getMarsMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🪨 Фобос", 2.5f, 4.0f, 0.12f, new ResourceLocation("lwapiya", "textures/fabos.png.png"), 0.32f, uv));
        m.add(new Planet.Moon("🪨 Деймос", 4.0f, 2.4f, 0.10f, new ResourceLocation("lwapiya", "textures/deumos.png"), 1.26f, uv));
        return m;
    }
    public static List<Planet.Moon> getJupiterMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🌋 Ио", 2.8f, 1.6f, 0.28f, new ResourceLocation("lwapiya", "textures/io.png"), 1.77f, uv));
        m.add(new Planet.Moon("🧊 Европа", 3.5f, 1.24f, 0.26f, new ResourceLocation("lwapiya", "textures/evrope.png"), 3.55f, uv));
        m.add(new Planet.Moon("⭐ Ганимед", 4.5f, 0.96f, 0.32f, new ResourceLocation("lwapiya", "textures/gimed.png"), 7.15f, uv));
        m.add(new Planet.Moon("🌑 Каллисто", 6.0f, 0.64f, 0.30f, new ResourceLocation("lwapiya", "textures/kalistro.png"), 16.69f, uv));
        return m;
    }
    public static List<Planet.Moon> getSaturnMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🌑 Титан", 5.0f, 0.9f, 0.35f, new ResourceLocation("lwapiya", "textures/titan.png"), 15.95f, uv));
        m.add(new Planet.Moon("🧊 Энцелад", 3.2f, 1.6f, 0.15f, new ResourceLocation("lwapiya", "textures/enceland.png"), 1.37f, uv));
        m.add(new Planet.Moon("🌑 Рея", 4.0f, 1.2f, 0.20f, new ResourceLocation("lwapiya", "textures/rea.png"), 4.52f, uv));
        m.add(new Planet.Moon("🌑 Диона", 3.7f, 1.36f, 0.18f, new ResourceLocation("lwapiya", "textures/diona.png"), 2.74f, uv));
        return m;
    }
    public static List<Planet.Moon> getUranusMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🌑 Титания", 4.2f, 1.0f, 0.22f, new ResourceLocation("lwapiya", "textures/titania.png"), 8.71f, uv));
        m.add(new Planet.Moon("🌑 Оберон", 5.0f, 0.8f, 0.21f, new ResourceLocation("lwapiya", "textures/oberon.png"), 13.46f, uv));
        m.add(new Planet.Moon("🌑 Умбриэль", 3.5f, 1.3f, 0.16f, new ResourceLocation("lwapiya", "textures/umbriel.png"), 4.14f, uv));
        return m;
    }
    public static List<Planet.Moon> getNeptuneMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🌑 Тритон", 4.5f, 0.96f, 0.25f, new ResourceLocation("lwapiya", "textures/triton.png"), 5.88f, 0.02f, true, uv));
        m.add(new Planet.Moon("🌑 Нериеда", 7.0f, 0.5f, 0.14f, new ResourceLocation("lwapiya", "textures/nereid.png"), 360.0f, uv));
        return m;
    }
    public static List<Planet.Moon> getPlutoMoons(float[][] uv) {
        List<Planet.Moon> m = new ArrayList<>();
        m.add(new Planet.Moon("🌑 Харон", 3.0f, 1.6f, 0.32f, new ResourceLocation("lwapiya", "textures/charon.png"), 6.39f, uv));
        return m;
    }
}