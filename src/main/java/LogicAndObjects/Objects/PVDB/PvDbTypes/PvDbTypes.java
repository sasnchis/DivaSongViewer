package LogicAndObjects.Objects.PVDB.PvDbTypes;

import LogicAndObjects.Objects.PVDB.PvDbOtherTypes.Difficulties.DifficultyUtility;
import Utility.MyUtilities;
import GlobalResourses.App.MyFilter;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Locale;
import java.util.regex.Pattern;

public enum PvDbTypes implements MyFilter {
    ANY(str -> true),
    POSITIVE_INTEGER(str -> MyUtilities.isInteger(str) >= 0),
    POSITIVE_DOUBLE(str -> MyUtilities.toDouble(str) >= -1),
    PERFORMER_NUM(str -> (MyUtilities.isInteger(str) >= 1) && (MyUtilities.isInteger(str) <= 6)),
    DIFF_STYLE(str -> (DifficultyUtility.toDouble(str) >= 0)),
    PERFORMER_TYPE(str -> true), // because use different logic
    DATE(str -> {
        try {
            DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyyMMdd", Locale.ENGLISH);
            LocalDate date = LocalDate.parse(str, formatter);
            return date.isAfter(LocalDate.of(2000, 1, 1));
        } catch (Exception e) {return false;}
    }),
    FOLDER(str -> true), // TODO
    ENGLISH(str -> Pattern.matches("[a-zA-Z]+", str)),
    TRUE_OR_FALSE(str -> MyUtilities.isInteger(str) == 0 || MyUtilities.isInteger(str) == 1);

    private final MyFilter filter;

    PvDbTypes(MyFilter filter) {
        this.filter = filter;
    }

    @Override
    public boolean filter(String s) {
        return filter.filter(s);
    }
}
