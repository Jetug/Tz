package com.nukateam.tz.database;

import jakarta.persistence.SharedCacheMode;
import jakarta.persistence.ValidationMode;
import jakarta.persistence.spi.ClassTransformer;
import jakarta.persistence.spi.PersistenceUnitInfo;
import jakarta.persistence.spi.PersistenceUnitTransactionType;
import org.hibernate.jpa.HibernatePersistenceProvider;

import javax.sql.DataSource;
import java.net.URL;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public class SimplePersistenceUnit implements PersistenceUnitInfo {

    private final String name;
    private final Properties properties;

    public SimplePersistenceUnit(String name, Map<String, Object> settings) {
        this.name = name;
        this.properties = new Properties();
        this.properties.putAll(settings);
    }

    @Override
    public String getPersistenceUnitName() { return name; }

    @Override
    public String getPersistenceProviderClassName() { return HibernatePersistenceProvider.class.getName(); }

    @Override
    public PersistenceUnitTransactionType getTransactionType() { return PersistenceUnitTransactionType.RESOURCE_LOCAL; }

    @Override
    public DataSource getJtaDataSource() { return null; }

    @Override
    public DataSource getNonJtaDataSource() { return null; }

    @Override
    public List<String> getManagedClassNames() { return Collections.emptyList(); }

    @Override
    public List<String> getMappingFileNames() { return Collections.emptyList(); }

    @Override
    public List<URL> getJarFileUrls() { return Collections.emptyList(); }

    @Override
    public URL getPersistenceUnitRootUrl() { return null; }

    @Override
    public boolean excludeUnlistedClasses() { return false; }

    @Override
    public SharedCacheMode getSharedCacheMode() { return SharedCacheMode.UNSPECIFIED; }

    @Override
    public ValidationMode getValidationMode() { return ValidationMode.NONE; }

    @Override
    public Properties getProperties() { return properties; }

    @Override
    public String getPersistenceXMLSchemaVersion() { return "2.1"; }

    @Override
    public ClassLoader getClassLoader() { return this.getClass().getClassLoader(); }

    @Override
    public void addTransformer(ClassTransformer transformer) {}

    @Override
    public ClassLoader getNewTempClassLoader() { return this.getClass().getClassLoader(); }
}
