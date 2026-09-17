
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import com.linkedin.avro.fastserde.generated.avro.TestEnum;
import com.linkedin.avroutil1.Enums;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericArray;
import org.apache.avro.io.Decoder;
import org.apache.avro.util.Utf8;

public class Map_of_Map_of_Array_of_ENUM_SpecificDeserializer_171331315_171331315
    implements FastDeserializer<Map<Utf8, Map<Utf8, List<TestEnum>>>>
{

    private final Schema readerSchema;

    public Map_of_Map_of_Array_of_ENUM_SpecificDeserializer_171331315_171331315(Schema readerSchema) {
        this.readerSchema = readerSchema;
    }

    public Map<Utf8, Map<Utf8, List<TestEnum>>> deserialize(Map<Utf8, Map<Utf8, List<TestEnum>>> reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        Map<Utf8, Map<Utf8, List<TestEnum>>> map0 = null;
        long chunkLen0 = (decoder.readMapStart());
        if (chunkLen0 > 0) {
            map0 = ((Map)(customization).getNewMapOverrideFunc().apply((reuse), ((int) chunkLen0)));
            do {
                for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                    Utf8 key0 = (decoder.readString(null));
                    Map<Utf8, List<TestEnum>> mapValue0 = null;
                    long chunkLen1 = (decoder.readMapStart());
                    if (chunkLen1 > 0) {
                        mapValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, ((int) chunkLen1)));
                        do {
                            for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                                Utf8 key1 = (decoder.readString(null));
                                List<TestEnum> mapValueValue0 = null;
                                long chunkLen2 = (decoder.readArrayStart());
                                if (null instanceof List) {
                                    mapValueValue0 = ((List) null);
                                    if (mapValueValue0 instanceof GenericArray) {
                                        ((GenericArray) mapValueValue0).reset();
                                    } else {
                                        mapValueValue0 .clear();
                                    }
                                } else {
                                    mapValueValue0 = new ArrayList<TestEnum>(((int) chunkLen2));
                                }
                                while (chunkLen2 > 0) {
                                    for (int counter2 = 0; (counter2 <chunkLen2); counter2 ++) {
                                        mapValueValue0 .add(Enums.getConstant(TestEnum.class, (decoder.readEnum())));
                                    }
                                    chunkLen2 = (decoder.arrayNext());
                                }
                                mapValue0 .put(key1, mapValueValue0);
                            }
                            chunkLen1 = (decoder.mapNext());
                        } while (chunkLen1 > 0);
                    } else {
                        mapValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, 0));
                    }
                    map0 .put(key0, mapValue0);
                }
                chunkLen0 = (decoder.mapNext());
            } while (chunkLen0 > 0);
        } else {
            map0 = ((Map)(customization).getNewMapOverrideFunc().apply((reuse), 0));
        }
        return map0;
    }

}
