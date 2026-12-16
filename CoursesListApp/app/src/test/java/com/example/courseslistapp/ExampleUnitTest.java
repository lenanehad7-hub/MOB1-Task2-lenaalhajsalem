package com.example.courseslistapp;

import org.junit.Test;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Base64;

public class ExampleUnitTest {

    @Test
    public void generatePngImages() throws IOException {
        File drawableDir = new File("src/main/res/drawable");
        if (!drawableDir.exists()) {
            drawableDir.mkdirs();
        }

        String[] courseNames = {
            "image_architecture", "image_crafts", "image_business", "image_culinary",
            "image_design", "image_ecology", "image_engineering", "image_fashion",
            "image_film", "image_gaming", "image_geology", "image_history",
            "image_journalism", "image_law", "image_lifestyle", "image_music",
            "image_painting", "image_photography", "image_physics", "image_tech"
        };

        for (String name : courseNames) {
            File xmlFile = new File(drawableDir, name + ".xml");
            if (xmlFile.exists()) {
                xmlFile.delete();
            }
        }

        String base64Png = "iVBORw0KGgoAAAANSUhEUgAAAAEAAAABCAYAAAAfFcSJAAAADUlEQVR42mNk+M9QDwADhgGAWjR9awAAAABJRU5ErkJggg==";
        byte[] pngBytes = Base64.getDecoder().decode(base64Png);

        for (String name : courseNames) {
            File outFile = new File(drawableDir, name + ".png");
            try (FileOutputStream fos = new FileOutputStream(outFile)) {
                fos.write(pngBytes);
            }
        }
    }
}
