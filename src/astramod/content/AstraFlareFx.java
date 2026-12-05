package astramod.content;

import arc.math.*;
import arc.math.geom.*;
import arc.graphics.*;
import arc.graphics.g2d.*;
import mindustry.game.Team;
import mindustry.graphics.*;
import mindustry.entities.*;
import mindustry.entities.bullet.*;
import mindustry.gen.*;

public class AstraFlareFx {
    public static final Rand rand = new Rand();
    public static final Vec2 vec = new Vec2();
    // Default tri values for all flares
    public static final float defWidth = 6f, defLen = 15f, defBackLen = 3f, defLightRad = 15f;

    // Default values for starFlare()
    public static final float defaultStarLifetime = 15f;
    public static final int defaultStarPoints = 4;

    /** See {@link #colorFlare(Color, Color, float)}. */
    public static Effect colorFlare(BasicBulletType b) {
        return colorFlare(b, 1f);
    }

    /** See {@link #colorFlare(Color, Color, float)}. */
    public static Effect colorFlare(BasicBulletType b, float scale) {
        return colorFlare(b.frontColor, b.backColor, scale);
    }

    /** See {@link #colorFlare(Color, Color, float)}. */
    public static Effect colorFlare(Color lightColor, Color darkColor) {
        return colorFlare(lightColor, darkColor, 1f);
    }

    /** Creates a single-color muzzle flare. */
    public static Effect colorFlare(Color lightColor, Color darkColor, float scale) {
        return new Effect(AstraFx.DEFAULT_LIFETIME + scale, e -> {
            float width = (defWidth * scale) * e.fout();
            Draw.color(lightColor, darkColor, e.fin());
            Drawf.tri(e.x, e.y, width, (defLen * scale) * e.fout(), e.rotation);
            Drawf.tri(e.x, e.y, width, (defBackLen * scale) * e.fout(), e.rotation + 180f);
            Drawf.light(e.x, e.y, defLightRad, lightColor, 0.7f * e.fout());
        });
    }

    /** See {@link #energyFlare(Color, Color, Color, float)}. */
    public static Effect energyFlare(BasicBulletType b, Color darkerColor) {
        return energyFlare(b, darkerColor, 1f);
    }

    /** See {@link #energyFlare(Color, Color, Color, float)}. */
    public static Effect energyFlare(BasicBulletType b, Color darkerColor, float scale) {
        return energyFlare(b.frontColor, b.backColor, darkerColor, scale);
    }

    /** See {@link #energyFlare(Color, Color, Color, float)}. */
    public static Effect energyFlare(Color lightColor, Color darkColor, Color darkerColor) {
        return energyFlare(lightColor, darkColor, darkerColor, 1f);
    }

    /** Creates a muzzle flare with two colors. Mostly for energy weapons. */
    public static Effect energyFlare(Color lightColor, Color darkColor, Color darkerColor, float scale) {
        return new Effect((AstraFx.DEFAULT_LIFETIME + scale), e -> {
            float w = (defWidth * scale) * e.fout();
            Draw.color(darkColor, darkerColor, e.finpowdown());
            Drawf.tri(e.x, e.y, w, (defLen * scale) * e.fout(), e.rotation);

            Draw.color(lightColor, darkColor, e.finpowdown());
            Drawf.tri(e.x, e.y, w, (7f * scale) * e.fout(), e.rotation);
            Drawf.tri(e.x, e.y, w, (4f * scale) * e.fout(), e.rotation + 180f);
            Drawf.light(e.x, e.y, defLightRad, darkColor, 0.7f * e.fout());
        });
    }

    /** See {@link #triFlare(Color, Color, float)}. */
    public static Effect triFlare(BasicBulletType b) {
        return triFlare(b, 1f);
    }

    /** See {@link #triFlare(Color, Color, float)}. */
    public static Effect triFlare(BasicBulletType b, float scale) {
        return triFlare(b.frontColor, b.backColor, scale);
    }

    /** See {@link #triFlare(Color, Color, float)}. */
    public static Effect triFlare(Color lightColor, Color darkColor) {
        return triFlare(lightColor, darkColor, 1f);
    }

    /** Creates a muzzle flare with 3 points. */
    public static Effect triFlare(Color lightColor, Color darkColor, float scale) {
        return new Effect((AstraFx.DEFAULT_LIFETIME + scale), e -> {
            Draw.color(darkColor, e.fout());
            float w = (defWidth * scale) * e.fout();
            for (int i : Mathf.signs) {
                Drawf.tri(e.x, e.y, w, (9f * scale) * e.fout(), e.rotation + 45f * i);
            }
            Drawf.tri(e.x, e.y, w, (defLen * scale) * e.fout(), e.rotation);

            Draw.color(lightColor);
            Drawf.tri(e.x, e.y, w, (7f * scale) * e.fout(), e.rotation);
            Drawf.tri(e.x, e.y, w, (5f * scale) * e.fout(), e.rotation + 180f);
            Drawf.light(e.x, e.y, defLightRad, darkColor, 0.7f * e.fout());
        });
    }

    /** See {@link #tFlare(Color, Color, Color, float)}. */
    public static Effect tFlare(BasicBulletType b, Color darkerColor) { return tFlare(b, darkerColor, 1f); }

    /** See {@link #tFlare(Color, Color, Color, float)}. */
    public static Effect tFlare(BasicBulletType b, Color darkerColor, float scale) {
        return tFlare(b.frontColor, b.backColor, darkerColor, scale);
    }

    /** See {@link #tFlare(Color, Color, Color, float)}. */
    public static Effect tFlare(Color lightColor, Color darkColor, float scale) {
        return tFlare(lightColor, darkColor, darkColor, scale);
    }

    /** See {@link #tFlare(Color, Color, Color, float)}. */
    public static Effect tFlare(Color lightColor, Color darkColor, Color darkerColor) {
        return tFlare(lightColor, darkColor, darkerColor, 1f);
    }

    /** Make T-shaped muzzle flares. */
    public static Effect tFlare(Color lightColor, Color darkColor, Color darkerColor, float scale) {
        return new Effect((AstraFx.DEFAULT_LIFETIME + scale), e -> {
            float w = (5f * scale) * e.fout();
            Draw.color(darkColor, darkerColor, e.finpowdown());
            for (int i : Mathf.signs) {
                Drawf.tri(e.x, e.y, w, (8f * scale) * e.foutpowdown(), e.rotation + 90f * i);
            }
            Drawf.tri(e.x, e.y, w, (20f * scale) * e.fout(), e.rotation);
            Draw.color(lightColor, darkColor, e.finpowdown());
            Drawf.tri(e.x, e.y, w, (10f * scale) * e.fout(), e.rotation);
            Drawf.tri(e.x, e.y, w, (5f * scale) * e.fout(), e.rotation + 180f);

            Drawf.light(e.x, e.y, defLightRad, darkColor, 0.7f * e.fout());
        });
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(BasicBulletType b) { return starFlare(b.frontColor, b.backColor); }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(BasicBulletType b, int points, float scale) {
        return starFlare(b.frontColor, b.backColor, points, scale);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(BasicBulletType b, float scale) {
        return starFlare(b.frontColor, b.backColor, scale);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(BasicBulletType b, int points) { return starFlare(b.frontColor, b.backColor, points); }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(BasicBulletType b, int points, float scale, float lifetime) {
        return starFlare(b.frontColor, b.frontColor, points, scale, lifetime);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(Color lightColor, Color darkColor) {
        return starFlare(lightColor, darkColor, defaultStarPoints, 1f, defaultStarLifetime);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(Color lightColor, Color darkColor, int points) {
        return starFlare(lightColor, darkColor, points, 1f, defaultStarLifetime);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(Color lightColor, Color darkColor, float scale) {
        return starFlare(lightColor, darkColor, defaultStarPoints, scale, defaultStarLifetime);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(Color lightColor, Color darkColor, int points, float scale) {
        return starFlare(lightColor, darkColor, points, scale, 0f, defaultStarLifetime);
    }

    /** See {@link #starFlare(Color, Color, int, float, float, float)}. */
    public static Effect starFlare(Color lightColor, Color darkColor, int points, float scale, float lifetime) {
        return starFlare(lightColor, darkColor, points, scale, 0f, lifetime);
    }

    /** Make star-shaped flares. Customizable point count, height, width, and lifetime. default length 16f, 8f; width */
    public static Effect starFlare(Color lightColor, Color darkColor, int points, float scale, float rot, float lifetime) {
        return new Effect(lifetime, e -> {
            float w = 6f * scale;
            Draw.color(darkColor);
            for(int i = 0; i < points; i++){
                float angle = i * 360f / points + e.rotation;
                Drawf.tri(e.x , e.y, w, (16f * scale) * e.fout(), angle + 180f + rot);
            }
            Draw.color(lightColor);
            for(int i = 0; i < points; i++){
                float angle = i * 360f / points + e.rotation;
                Drawf.tri(e.x , e.y, w, (8f * scale) * e.fout(), angle + 180f + rot);
            }
            Drawf.light(e.x, e.y, defLightRad, lightColor, e.fout());
        });
    }

    /** See {@link #crossFlare(Color, Color, float, float)} */
    public static Effect crossFlare(BasicBulletType b) {
        return crossFlare(b.frontColor, b.backColor);
    }

    /** See {@link #crossFlare(Color, Color, float, float)} */
    public static Effect crossFlare(BasicBulletType b, float scale) {
        return crossFlare(b.frontColor, b.backColor, scale);
    }

    /** See {@link #crossFlare(Color, Color, float, float)} */
    public static Effect crossFlare(BasicBulletType b, float scale, float lifetime) {
        return crossFlare(b.frontColor, b.backColor, scale, lifetime);
    }

    /** See {@link #crossFlare(Color, Color, float, float)} */
    public static Effect crossFlare(Color lightColor, Color darkColor) {
        return crossFlare(lightColor, darkColor, 1f, defaultStarLifetime);
    }

    /** See {@link #crossFlare(Color, Color, float, float)} */
    public static Effect crossFlare(Color lightColor, Color darkColor, float scale) {
        return crossFlare(lightColor, darkColor, scale, defaultStarLifetime);
    }

    /** X shaped starFlare(). Can only have 4 points.*/
    public static Effect crossFlare(Color lightColor, Color darkColor, float scale, float lifetime) {
        return starFlare(lightColor, darkColor, 4, scale, 45f, lifetime);
    }

    /** See {@link #teamFlare(float)}. */
    public static Effect teamFlare() { return teamFlare(1f); }

    /** Team-colored energyFlare */
    public static Effect teamFlare(float scale) {
        return new Effect((AstraFx.DEFAULT_LIFETIME + scale), e -> {
            Color lightColor = e.color, darkColor = e.color, darkerColor = e.color;
            if (e.data instanceof Teamc t) {
                Team team = t.team();
                lightColor = team.palette[0];
                darkColor = team.palette[1];
                darkerColor = team.palette[2];
            }
            float w = (defWidth * scale) * e.fout();

            Draw.color(darkColor, darkerColor, e.finpowdown());
            Drawf.tri(e.x, e.y, w, (defLen * scale) * e.fout(), e.rotation);

            Draw.color(lightColor, darkColor, e.finpowdown());
            Drawf.tri(e.x, e.y, w, (7f * scale) * e.fout(), e.rotation);
            Drawf.tri(e.x, e.y, w, (4f * scale) * e.fout(), e.rotation + 180f);
            Drawf.light(e.x, e.y, defLightRad, darkColor, 0.7f * e.fout());
        });
    }

    public static Effect serratedFlare(BasicBulletType b){
        return serratedFlare(b.frontColor, b.backColor);
    }
    public static Effect serratedFlare(BasicBulletType b, float scale){
        return serratedFlare(b.frontColor, b.backColor, scale);
    }
    public static Effect serratedFlare(BasicBulletType b, float scale, float serrationLen){
        return serratedFlare(b.frontColor, b.backColor, scale, serrationLen);
    }
    public static Effect serratedFlare(BasicBulletType b, float scale, int serrations){
        return serratedFlare(b.frontColor, b.backColor, scale, serrations);
    }

    public static Effect serratedFlare(Color lightColor, Color darkColor) {
        return serratedFlare(lightColor, darkColor, 1);
    }
    public static Effect serratedFlare(Color lightColor, Color darkColor, float scale) {
        return serratedFlare(lightColor, darkColor, scale, 3, 15f);
    }
    public static Effect serratedFlare(Color lightColor, Color darkColor, float scale, float serrationLen) {
        return serratedFlare(lightColor, darkColor, scale, 3, serrationLen);
    }
    public static Effect serratedFlare(Color lightColor, Color darkColor, float scale, int serrations) {
        return serratedFlare(lightColor, darkColor, scale, serrations, 15f);
    }

    public static Effect serratedFlare(Color lightColor, Color darkColor, float scale, int serrations, float serrationLen) {
        return new Effect(24f, e -> {
            float l = 24f * scale;
            float w = 10f * scale;

            Draw.color(lightColor, darkColor, e.fin());
            for(int i = 0; i < serrations; i++){
                vec.trns(e.rotation, (i * (l * 0.8f) / serrations));
                float sl = Mathf.clamp(e.fout()) * ((serrationLen * scale) - i * (5f * scale));
                for (int c : Mathf.signs) {
                    Drawf.tri(e.x + vec.x, e.y + vec.y, (6f * scale) * e.fout(), sl * e.foutpowdown(), e.rotation + 90f * c);
                }
            }

            Drawf.tri(e.x, e.y, w * e.fout(), l, e.rotation);
            Drawf.tri(e.x, e.y, w * e.fout(), 12f * scale, e.rotation + 180f);
            Drawf.light(e.x, e.y, 7f, darkColor, 0.7f * e.fout());
        });
    }
}
