
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.List;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import org.apache.avro.AvroTypeException;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericArray;
import org.apache.avro.generic.GenericEnumSymbol;
import org.apache.avro.generic.IndexedRecord;
import org.apache.avro.io.Decoder;

public class FastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion_GenericDeserializer_1096051751_1808216784
    implements FastDeserializer<IndexedRecord>
{

    private final Schema readerSchema;
    private final Schema nestedEnumArray0;
    private final Schema nestedEnumArrayOptionArrayElemSchema0;
    private final Schema nestedEnumArrayOptionElemArrayElemSchema0;

    public FastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion_GenericDeserializer_1096051751_1808216784(Schema readerSchema) {
        this.readerSchema = readerSchema;
        this.nestedEnumArray0 = readerSchema.getField("nestedEnumArray").schema();
        this.nestedEnumArrayOptionArrayElemSchema0 = nestedEnumArray0 .getElementType();
        this.nestedEnumArrayOptionElemArrayElemSchema0 = nestedEnumArrayOptionArrayElemSchema0 .getElementType();
    }

    public IndexedRecord deserialize(IndexedRecord reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        return deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0((reuse), (decoder), (customization));
    }

    public IndexedRecord deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0(Object reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        IndexedRecord fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0;
        if ((((reuse)!= null)&&((reuse) instanceof IndexedRecord))&&(((IndexedRecord)(reuse)).getSchema() == readerSchema)) {
            fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0 = ((IndexedRecord)(reuse));
        } else {
            fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0 = new org.apache.avro.generic.GenericData.Record(readerSchema);
        }
        int unionIndex0 = (decoder.readIndex());
        if (unionIndex0 == 0) {
            throw new AvroTypeException("Found \"null\", expecting {\"type\":\"array\",\"items\":{\"type\":\"array\",\"items\":{\"type\":\"enum\",\"name\":\"testEnum\",\"namespace\":\"com.linkedin.avro.fastserde.generated.avro\",\"doc\":\"\",\"symbols\":[\"A\",\"B\",\"C\"]}}}");
        } else {
            if (unionIndex0 == 1) {
                List<List<GenericEnumSymbol>> nestedEnumArrayOption0 = null;
                long chunkLen0 = (decoder.readArrayStart());
                Object oldArray0 = fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0 .get(0);
                if (oldArray0 instanceof List) {
                    nestedEnumArrayOption0 = ((List) oldArray0);
                    if (nestedEnumArrayOption0 instanceof GenericArray) {
                        ((GenericArray) nestedEnumArrayOption0).reset();
                    } else {
                        nestedEnumArrayOption0 .clear();
                    }
                } else {
                    nestedEnumArrayOption0 = new org.apache.avro.generic.GenericData.Array<List<GenericEnumSymbol>>(((int) chunkLen0), nestedEnumArray0);
                }
                while (chunkLen0 > 0) {
                    for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                        Object nestedEnumArrayOptionArrayElementReuseVar0 = null;
                        if (oldArray0 instanceof GenericArray) {
                            nestedEnumArrayOptionArrayElementReuseVar0 = ((GenericArray) oldArray0).peek();
                        }
                        List<GenericEnumSymbol> nestedEnumArrayOptionElem0 = null;
                        long chunkLen1 = (decoder.readArrayStart());
                        if (nestedEnumArrayOptionArrayElementReuseVar0 instanceof List) {
                            nestedEnumArrayOptionElem0 = ((List) nestedEnumArrayOptionArrayElementReuseVar0);
                            if (nestedEnumArrayOptionElem0 instanceof GenericArray) {
                                ((GenericArray) nestedEnumArrayOptionElem0).reset();
                            } else {
                                nestedEnumArrayOptionElem0 .clear();
                            }
                        } else {
                            nestedEnumArrayOptionElem0 = new org.apache.avro.generic.GenericData.Array<GenericEnumSymbol>(((int) chunkLen1), nestedEnumArrayOptionArrayElemSchema0);
                        }
                        while (chunkLen1 > 0) {
                            for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                                nestedEnumArrayOptionElem0 .add(new org.apache.avro.generic.GenericData.EnumSymbol(nestedEnumArrayOptionElemArrayElemSchema0, nestedEnumArrayOptionElemArrayElemSchema0 .getEnumSymbols().get((decoder.readEnum()))));
                            }
                            chunkLen1 = (decoder.arrayNext());
                        }
                        nestedEnumArrayOption0 .add(nestedEnumArrayOptionElem0);
                    }
                    chunkLen0 = (decoder.arrayNext());
                }
                fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0 .put(0, nestedEnumArrayOption0);
            } else {
                throw new RuntimeException(("Illegal union index for 'nestedEnumArray': "+ unionIndex0));
            }
        }
        return fastGenericDeserializerGeneratorTest_shouldReadNestedArrayOfEnumsDemotedFromUnion0;
    }

}
