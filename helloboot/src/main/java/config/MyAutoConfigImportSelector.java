package config;

import org.springframework.boot.context.annotation.ImportCandidates;
import org.springframework.context.annotation.DeferredImportSelector;
import org.springframework.core.type.AnnotationMetadata;

import java.util.stream.StreamSupport;

public class MyAutoConfigImportSelector implements DeferredImportSelector {

    private final ClassLoader classLoader;

    public MyAutoConfigImportSelector(ClassLoader classLoader) {
        this.classLoader = classLoader;
    }

    @Override
    public String[] selectImports(AnnotationMetadata importingClassMetadata) {
        // 자동 구성 대상 Configuration 후보들을 읽어오는
        ImportCandidates importCandidates = ImportCandidates.load(MyAutoConfiguration.class, classLoader);

        return StreamSupport.stream(importCandidates.spliterator(), false)
                .toArray(String[] :: new);
    }
}
