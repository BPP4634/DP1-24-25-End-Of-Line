package es.us.dp1.l2_03_24_25.endofline.statistic.builder;

import org.jpatterns.gof.BuilderPattern;
import org.springframework.stereotype.Component;

import es.us.dp1.l2_03_24_25.endofline.statistic.GlobalStatistics;

@Component
@BuilderPattern.Director(participants = { GlobalStatistics.class, GlobalStatisticsBuilder.class })
public class GlobalStatisticsBuilderDirector {

    public InterfaceGlobalStatisticsBuilder getBuilder() {
        return new GlobalStatisticsBuilder();
    }

}
