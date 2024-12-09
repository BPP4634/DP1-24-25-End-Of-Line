package es.us.dp1.l2_03_24_25.endofline.util;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

public class AuxForPageable {

    public static Pageable obtainPage(Integer page, Integer size, Sort sort) {
        Integer defaultPage = 0;
        Integer defaultSize = Integer.MAX_VALUE;
        if (size==null) {
            size=defaultSize;
            if (page==null) {
                page=defaultPage;
            }
        }
        return PageRequest.of(page, size, sort);
    }

    public static Pageable obtainPage(Integer page, Integer size) {
        Integer defaultPage = 0;
        Integer defaultSize = Integer.MAX_VALUE;
        if (size==null) {
            size=defaultSize;
            if (page==null) {
                page=defaultPage;
            }
        }
        return PageRequest.of(page, size);
    }
    
}
