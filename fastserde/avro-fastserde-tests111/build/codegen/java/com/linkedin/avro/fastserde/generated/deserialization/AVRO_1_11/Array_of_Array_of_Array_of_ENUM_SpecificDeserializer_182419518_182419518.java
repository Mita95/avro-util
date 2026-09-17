
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import com.linkedin.avro.fastserde.generated.avro.TestEnum;
import com.linkedin.avroutil1.Enums;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericArray;
import org.apache.avro.io.Decoder;

public class Array_of_Array_of_Array_of_ENUM_SpecificDeserializer_182419518_182419518
    implements FastDeserializer<List<List<List<TestEnum>>>>
{

    private final Schema readerSchema;

    public Array_of_Array_of_Array_of_ENUM_SpecificDeserializer_182419518_182419518(Schema readerSchema) {
        this.readerSchema = readerSchema;
    }

    public List<List<List<TestEnum>>> deserialize(List<List<List<TestEnum>>> reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        List<List<List<TestEnum>>> array0 = null;
        long chunkLen0 = (decoder.readArrayStart());
        if ((reuse) instanceof List) {
            array0 = ((List)(reuse));
            if (array0 instanceof GenericArray) {
                ((GenericArray) array0).reset();
            } else {
                array0 .clear();
            }
        } else {
            array0 = new ArrayList<List<List<TestEnum>>>(((int) chunkLen0));
        }
        while (chunkLen0 > 0) {
            for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                Object arrayArrayElementReuseVar0 = null;
                if ((reuse) instanceof GenericArray) {
                    arrayArrayElementReuseVar0 = ((GenericArray)(reuse)).peek();
                }
                List<List<TestEnum>> arrayElem0 = null;
                long chunkLen1 = (decoder.readArrayStart());
                if (arrayArrayElementReuseVar0 instanceof List) {
                    arrayElem0 = ((List) arrayArrayElementReuseVar0);
                    if (arrayElem0 instanceof GenericArray) {
                        ((GenericArray) arrayElem0).reset();
                    } else {
                        arrayElem0 .clear();
                    }
                } else {
                    arrayElem0 = new ArrayList<List<TestEnum>>(((int) chunkLen1));
                }
                while (chunkLen1 > 0) {
                    for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                        Object arrayElemArrayElementReuseVar0 = null;
                        if (arrayArrayElementReuseVar0 instanceof GenericArray) {
                            arrayElemArrayElementReuseVar0 = ((GenericArray) arrayArrayElementReuseVar0).peek();
                        }
                        List<TestEnum> arrayElemElem0 = null;
                        long chunkLen2 = (decoder.readArrayStart());
                        if (arrayElemArrayElementReuseVar0 instanceof List) {
                            arrayElemElem0 = ((List) arrayElemArrayElementReuseVar0);
                            if (arrayElemElem0 instanceof GenericArray) {
                                ((GenericArray) arrayElemElem0).reset();
                            } else {
                                arrayElemElem0 .clear();
                            }
                        } else {
                            arrayElemElem0 = new ArrayList<TestEnum>(((int) chunkLen2));
                        }
                        while (chunkLen2 > 0) {
                            for (int counter2 = 0; (counter2 <chunkLen2); counter2 ++) {
                                arrayElemElem0 .add(Enums.getConstant(TestEnum.class, (decoder.readEnum())));
                            }
                            chunkLen2 = (decoder.arrayNext());
                        }
                        arrayElem0 .add(arrayElemElem0);
                    }
                    chunkLen1 = (decoder.arrayNext());
                }
                array0 .add(arrayElem0);
            }
            chunkLen0 = (decoder.arrayNext());
        }
        return array0;
    }

}
