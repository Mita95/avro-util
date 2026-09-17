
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

public class Map_of_Array_of_Array_of_ENUM_SpecificDeserializer_1773705155_1773705155
    implements FastDeserializer<Map<Utf8, List<List<TestEnum>>>>
{

    private final Schema readerSchema;

    public Map_of_Array_of_Array_of_ENUM_SpecificDeserializer_1773705155_1773705155(Schema readerSchema) {
        this.readerSchema = readerSchema;
    }

    public Map<Utf8, List<List<TestEnum>>> deserialize(Map<Utf8, List<List<TestEnum>>> reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        Map<Utf8, List<List<TestEnum>>> map0 = null;
        long chunkLen0 = (decoder.readMapStart());
        if (chunkLen0 > 0) {
            map0 = ((Map)(customization).getNewMapOverrideFunc().apply((reuse), ((int) chunkLen0)));
            do {
                for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                    Utf8 key0 = (decoder.readString(null));
                    List<List<TestEnum>> mapValue0 = null;
                    long chunkLen1 = (decoder.readArrayStart());
                    if (null instanceof List) {
                        mapValue0 = ((List) null);
                        if (mapValue0 instanceof GenericArray) {
                            ((GenericArray) mapValue0).reset();
                        } else {
                            mapValue0 .clear();
                        }
                    } else {
                        mapValue0 = new ArrayList<List<TestEnum>>(((int) chunkLen1));
                    }
                    while (chunkLen1 > 0) {
                        for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                            Object mapValueArrayElementReuseVar0 = null;
                            if (null instanceof GenericArray) {
                                mapValueArrayElementReuseVar0 = ((GenericArray) null).peek();
                            }
                            List<TestEnum> mapValueElem0 = null;
                            long chunkLen2 = (decoder.readArrayStart());
                            if (mapValueArrayElementReuseVar0 instanceof List) {
                                mapValueElem0 = ((List) mapValueArrayElementReuseVar0);
                                if (mapValueElem0 instanceof GenericArray) {
                                    ((GenericArray) mapValueElem0).reset();
                                } else {
                                    mapValueElem0 .clear();
                                }
                            } else {
                                mapValueElem0 = new ArrayList<TestEnum>(((int) chunkLen2));
                            }
                            while (chunkLen2 > 0) {
                                for (int counter2 = 0; (counter2 <chunkLen2); counter2 ++) {
                                    mapValueElem0 .add(Enums.getConstant(TestEnum.class, (decoder.readEnum())));
                                }
                                chunkLen2 = (decoder.arrayNext());
                            }
                            mapValue0 .add(mapValueElem0);
                        }
                        chunkLen1 = (decoder.arrayNext());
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
