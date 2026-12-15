package dev.leilaalgarve.devprocess.checkstyle;

import com.tngtech.archunit.core.domain.JavaClasses;
import com.tngtech.archunit.junit.AnalyzeClasses;
import com.tngtech.archunit.junit.ArchTest;
import com.tngtech.archunit.lang.ArchRule;
import org.junit.jupiter.api.Test;

@AnalyzeClasses(packages = "dev.example")
class InputArchUnitRules {

    @ArchTest
    static final ArchRule NO_CYCLES = null;

    @ArchTest
    static void servicesDoNotUseControllers(JavaClasses classes) {
        int a = 1;
    }

    @Test
    void layersAreRespected() {
        int a = 1;
    }
}
