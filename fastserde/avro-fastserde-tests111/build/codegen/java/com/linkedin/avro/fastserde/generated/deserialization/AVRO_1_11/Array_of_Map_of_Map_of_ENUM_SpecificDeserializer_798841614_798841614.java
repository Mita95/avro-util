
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

public class Array_of_Map_of_Map_of_ENUM_SpecificDeserializer_798841614_798841614
    implements FastDeserializer<List<Map<Utf8, Map<Utf8, TestEnum>>>>
{

    private final Schema readerSchema;

    public Array_of_Map_of_Map_of_ENUM_SpecificDeserializer_798841614_798841614(Schema readerSchema) {
        this.readerSchema = readerSchema;
    }

    public List<Map<Utf8, Map<Utf8, TestEnum>>> deserialize(List<Map<Utf8, Map<Utf8, TestEnum>>> reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        List<Map<Utf8, Map<Utf8, TestEnum>>> array0 = null;
        long chunkLen0 = (decoder.readArrayStart());
        if ((reuse) instanceof List) {
            array0 = ((List)(reuse));
            if (array0 instanceof GenericArray) {
                ((GenericArray) array0).reset();
            } else {
                array0 .clear();
            }
        } else {
            array0 = new ArrayList<Map<Utf8, Map<Utf8, TestEnum>>>(((int) chunkLen0));
        }
        while (chunkLen0 > 0) {
            for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                Object arrayArrayElementReuseVar0 = null;
                if ((reuse) instanceof GenericArray) {
                    arrayArrayElementReuseVar0 = ((GenericArray)(reuse)).peek();
                }
                Map<Utf8, Map<Utf8, TestEnum>> arrayElem0 = null;
                long chunkLen1 = (decoder.readMapStart());
                if (chunkLen1 > 0) {
                    arrayElem0 = ((Map)(customization).getNewMapOverrideFunc().apply(arrayArrayElementReuseVar0, ((int) chunkLen1)));
                    do {
                        for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                            Utf8 key0 = (decoder.readString(null));
                            Map<Utf8, TestEnum> arrayElemValue0 = null;
                            long chunkLen2 = (decoder.readMapStart());
                            if (chunkLen2 > 0) {
                                arrayElemValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, ((int) chunkLen2)));
                                do {
                                    for (int counter2 = 0; (counter2 <chunkLen2); counter2 ++) {
                                        Utf8 key1 = (decoder.readString(null));
                                        arrayElemValue0 .put(key1, Enums.getConstant(TestEnum.class, (decoder.readEnum())));
                                    }
                                    chunkLen2 = (decoder.mapNext());
                                } while (chunkLen2 > 0);
                            } else {
                                arrayElemValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, 0));
                            }
                            arrayElem0 .put(key0, arrayElemValue0);
                        }
                        chunkLen1 = (decoder.mapNext());
                    } while (chunkLen1 > 0);
                } else {
                    arrayElem0 = ((Map)(customization).getNewMapOverrideFunc().apply(arrayArrayElementReuseVar0, 0));
                }
                array0 .add(arrayElem0);
            }
            chunkLen0 = (decoder.arrayNext());
        }
        return array0;
    }

}
