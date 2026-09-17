
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.List;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericArray;
import org.apache.avro.generic.GenericEnumSymbol;
import org.apache.avro.generic.IndexedRecord;
import org.apache.avro.io.Decoder;

public class FastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion_GenericDeserializer_896149966_110541586
    implements FastDeserializer<IndexedRecord>
{

    private final Schema readerSchema;
    private final Schema nestedEnumArray0;
    private final Schema nestedEnumArrayArraySchema0;
    private final Schema nestedEnumArrayArrayElemSchema0;
    private final Schema nestedEnumArrayElemArrayElemSchema0;

    public FastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion_GenericDeserializer_896149966_110541586(Schema readerSchema) {
        this.readerSchema = readerSchema;
        this.nestedEnumArray0 = readerSchema.getField("nestedEnumArray").schema();
        this.nestedEnumArrayArraySchema0 = nestedEnumArray0 .getTypes().get(1);
        this.nestedEnumArrayArrayElemSchema0 = nestedEnumArrayArraySchema0 .getElementType();
        this.nestedEnumArrayElemArrayElemSchema0 = nestedEnumArrayArrayElemSchema0 .getElementType();
    }

    public IndexedRecord deserialize(IndexedRecord reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        return deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0((reuse), (decoder), (customization));
    }

    public IndexedRecord deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0(Object reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        IndexedRecord fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0;
        if ((((reuse)!= null)&&((reuse) instanceof IndexedRecord))&&(((IndexedRecord)(reuse)).getSchema() == readerSchema)) {
            fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0 = ((IndexedRecord)(reuse));
        } else {
            fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0 = new org.apache.avro.generic.GenericData.Record(readerSchema);
        }
        List<List<GenericEnumSymbol>> nestedEnumArray1 = null;
        long chunkLen0 = (decoder.readArrayStart());
        Object oldArray0 = fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0 .get(0);
        if (oldArray0 instanceof List) {
            nestedEnumArray1 = ((List) oldArray0);
            if (nestedEnumArray1 instanceof GenericArray) {
                ((GenericArray) nestedEnumArray1).reset();
            } else {
                nestedEnumArray1 .clear();
            }
        } else {
            nestedEnumArray1 = new org.apache.avro.generic.GenericData.Array<List<GenericEnumSymbol>>(((int) chunkLen0), nestedEnumArrayArraySchema0);
        }
        while (chunkLen0 > 0) {
            for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                Object nestedEnumArrayArrayElementReuseVar0 = null;
                if (oldArray0 instanceof GenericArray) {
                    nestedEnumArrayArrayElementReuseVar0 = ((GenericArray) oldArray0).peek();
                }
                List<GenericEnumSymbol> nestedEnumArrayElem0 = null;
                long chunkLen1 = (decoder.readArrayStart());
                if (nestedEnumArrayArrayElementReuseVar0 instanceof List) {
                    nestedEnumArrayElem0 = ((List) nestedEnumArrayArrayElementReuseVar0);
                    if (nestedEnumArrayElem0 instanceof GenericArray) {
                        ((GenericArray) nestedEnumArrayElem0).reset();
                    } else {
                        nestedEnumArrayElem0 .clear();
                    }
                } else {
                    nestedEnumArrayElem0 = new org.apache.avro.generic.GenericData.Array<GenericEnumSymbol>(((int) chunkLen1), nestedEnumArrayArrayElemSchema0);
                }
                while (chunkLen1 > 0) {
                    for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                        nestedEnumArrayElem0 .add(new org.apache.avro.generic.GenericData.EnumSymbol(nestedEnumArrayElemArrayElemSchema0, nestedEnumArrayElemArrayElemSchema0 .getEnumSymbols().get((decoder.readEnum()))));
                    }
                    chunkLen1 = (decoder.arrayNext());
                }
                nestedEnumArray1 .add(nestedEnumArrayElem0);
            }
            chunkLen0 = (decoder.arrayNext());
        }
        fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0 .put(0, nestedEnumArray1);
        return fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsPromotedToUnion0;
    }

}
