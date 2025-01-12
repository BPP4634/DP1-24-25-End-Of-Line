package es.us.dp1.l2_03_24_25.endofline.developers;

import java.io.FileReader;
import java.io.IOException;
import java.util.List;

import org.apache.maven.model.Developer;
import org.apache.maven.model.Model;
import org.apache.maven.model.io.xpp3.MavenXpp3Reader;
import org.codehaus.plexus.util.xml.pull.XmlPullParserException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@RequestMapping("api/v1/developers")
@Tag(name = "Developers", description = "Developers management API")
public class DevelopersController {
    List<Developer> developers;

    @Operation(
        summary = "Retrieves the developers",
        description = "Retrieves public information of the developers who have developed this app.")
    @GetMapping
    public List<Developer> getDevelopers() {
        if (developers == null)
            loadDevelopers();
        return developers;
    }

    private void loadDevelopers() {
        MavenXpp3Reader reader = new MavenXpp3Reader();
        try {
            Model model = reader.read(new FileReader("pom.xml"));
            developers = model.getDevelopers();
        } catch (IOException | XmlPullParserException e) {
            // TODO Auto-generated catch block
            e.printStackTrace();
        }

    }

}
