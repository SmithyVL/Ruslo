package tech.ruslo.yml.expander;

import org.springframework.beans.factory.config.YamlPropertiesFactoryBean;
import org.springframework.core.env.PropertiesPropertySource;
import org.springframework.core.env.PropertySource;
import org.springframework.core.io.support.EncodedResource;
import org.springframework.core.io.support.PropertySourceFactory;

import static java.util.Objects.requireNonNull;

public class YmlPropertySourceFactory implements PropertySourceFactory {
    @Override
    public PropertySource<?> createPropertySource(String name, EncodedResource resource) {
        var encodedResource = resource.getResource();
        var filename = encodedResource.getFilename();
        var factory = new YamlPropertiesFactoryBean();
        factory.setResources(encodedResource);
        return new PropertiesPropertySource(requireNonNull(filename), requireNonNull(factory.getObject()));
    }
}