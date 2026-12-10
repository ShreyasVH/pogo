package requests.forms;

import enums.ErrorCode;
import exceptions.BadRequestException;
import lombok.Getter;
import lombok.Setter;
import org.springframework.util.StringUtils;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
public class UpdateRequest
{
    private String name;
    private Integer number;
    private String imageUrl;
    private Long releaseDate;
    private boolean alolan = false;
    private boolean galarian = false;
    private boolean hisuian = false;
    private boolean shiny = false;
    private boolean female = false;
    private boolean costumed = false;
    private List<Long> types = new ArrayList<>();

    public void validate()
    {
        if(this.number != null && this.number < 0)
        {
            throw new BadRequestException(ErrorCode.INVALID_REQUEST.getCode(), "Invalid number");
        }
    }
}
