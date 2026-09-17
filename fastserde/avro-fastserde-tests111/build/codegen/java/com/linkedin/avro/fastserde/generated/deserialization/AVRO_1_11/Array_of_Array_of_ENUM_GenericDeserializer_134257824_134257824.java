
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.List;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericArray;
import org.apache.avro.generic.GenericEnumSymbol;
import org.apache.avro.io.Decoder;

public class Array_of_Array_of_ENUM_GenericDeserializer_134257824_134257824
    implements FastDeserializer<List<List<GenericEnumSymbol>>>
{

    private final Schema readerSchema;
    private final Schema arrayArrayElemSchema0;
    private final Schema arrayElemArrayElemSchema0;

    public Array_of_Array_of_ENUM_GenericDeserializer_134257824_134257824(Schema readerSchema) {
        this.readerSchema = readerSchema;
        this.arrayArrayElemSchema0 = readerSchema.getElementType();
        this.arrayElemArrayElemSchema0 = arrayArrayElemSchema0 .getElementType();
    }

    public List<List<GenericEnumSymbol>> deserialize(List<List<GenericEnumSymbol>> reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        List<List<GenericEnumSymbol>> array0 = null;
        long chunkLen0 = (decoder.readArrayStart());
        if ((reuse) instanceof List) {
            array0 = ((List)(reuse));
            if (array0 instanceof GenericArray) {
                ((GenericArray) array0).reset();
            } else {
                array0 .clear();
            }
        } else {
            array0 = new org.apache.avro.generic.GenericData.Array<List<GenericEnumSymbol>>(((int) chunkLen0), readerSchema);
        }
        while (chunkLen0 > 0) {
            for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                Object arrayArrayElementReuseVar0 = null;
                if ((reuse) instanceof GenericArray) {
                    arrayArrayElementReuseVar0 = ((GenericArray)(reuse)).peek();
                }
                List<GenericEnumSymbol> arrayElem0 = null;
                long chunkLen1 = (decoder.readArrayStart());
                if (arrayArrayElementReuseVar0 instanceof List) {
                    arrayElem0 = ((List) arrayArrayElementReuseVar0);
                    if (arrayElem0 instanceof GenericArray) {
                        ((GenericArray) arrayElem0).reset();
                    } else {
                        arrayElem0 .clear();
                    }
                } else {
                    arrayElem0 = new org.apache.avro.generic.GenericData.Array<GenericEnumSymbol>(((int) chunkLen1), arrayArrayElemSchema0);
                }
                while (chunkLen1 > 0) {
                    for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                        arrayElem0 .add(new org.apache.avro.generic.GenericData.EnumSymbol(arrayElemArrayElemSchema0, arrayElemArrayElemSchema0 .getEnumSymbols().get((decoder.readEnum()))));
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
