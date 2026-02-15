package creational.builder;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Builder
@Getter
@Setter
public class GenericPost {
    private String title;
    private String text;
    private String category;
}
