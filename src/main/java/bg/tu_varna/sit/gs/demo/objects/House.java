package bg.tu_varna.sit.gs.demo.objects;

import bg.tu_varna.sit.gs.demo.Danni;
import bg.tu_varna.sit.gs.demo.assets.RectangleGeometry;
import bg.tu_varna.sit.gs.demo.assets.TriangleGeometry;
import bg.tu_varna.sit.gs.mesh.DrawMode;
import bg.tu_varna.sit.gs.mesh.Mesh;
import bg.tu_varna.sit.gs.model.ModelElement;
import bg.tu_varna.sit.gs.scene.SceneObject;
import org.joml.Vector3f;

public class House extends SceneObject {
    private float t = 0f;
    private float step = Danni.STEP;

    public House() {
        if (!(step > 0f && step <= 1f)) {
            throw new IllegalArgumentException("Избери стъпка над 0 и до 1.");
        }
        buildHouse();
        getTransform().setScale(new Vector3f(Danni.SCALE, Danni.SCALE, 1f));
    }

    @Override
    public void update() {
        // Едни и същи три тежести и за двете координати.
        float a = (1f - t) * (1f - t);
        float b = 2f * (1f - t) * t;
        float c = t * t;
        float x = a*Danni.AX + b*Danni.BX + c*Danni.CX;
        float y = a*Danni.AY + b*Danni.BY + c*Danni.CY;
        getTransform().setTranslation(new Vector3f(x, y, 0f));

        t += step;
        if (t >= 1f || t <= 0f) {
            t = Math.clamp(t, 0f, 1f);
            step = -step;
        }
    }

    private void buildHouse() {
        Mesh baseMesh = new Mesh(DrawMode.TRIANGLES, new RectangleGeometry());
        ModelElement rectangle = new ModelElement(baseMesh);
        getModel().addElement(rectangle);

        Mesh roofMesh = new Mesh(DrawMode.TRIANGLES, new TriangleGeometry());
        ModelElement triangle = new ModelElement(roofMesh);
        getModel().addElement(triangle);
    }
}
