
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.Map;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericEnumSymbol;
import org.apache.avro.generic.IndexedRecord;
import org.apache.avro.io.Decoder;
import org.apache.avro.util.Utf8;

public class FastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion_GenericDeserializer_483329783_225710461
    implements FastDeserializer<IndexedRecord>
{

    private final Schema readerSchema;
    private final Schema nestedEnumMap0;
    private final Schema nestedEnumMapMapSchema0;
    private final Schema nestedEnumMapMapValueSchema0;
    private final Schema nestedEnumMapValueMapValueSchema0;

    public FastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion_GenericDeserializer_483329783_225710461(Schema readerSchema) {
        this.readerSchema = readerSchema;
        this.nestedEnumMap0 = readerSchema.getField("nestedEnumMap").schema();
        this.nestedEnumMapMapSchema0 = nestedEnumMap0 .getTypes().get(1);
        this.nestedEnumMapMapValueSchema0 = nestedEnumMapMapSchema0 .getValueType();
        this.nestedEnumMapValueMapValueSchema0 = nestedEnumMapMapValueSchema0 .getValueType();
    }

    public IndexedRecord deserialize(IndexedRecord reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        return deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0((reuse), (decoder), (customization));
    }

    public IndexedRecord deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0(Object reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        IndexedRecord fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0;
        if ((((reuse)!= null)&&((reuse) instanceof IndexedRecord))&&(((IndexedRecord)(reuse)).getSchema() == readerSchema)) {
            fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0 = ((IndexedRecord)(reuse));
        } else {
            fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0 = new org.apache.avro.generic.GenericData.Record(readerSchema);
        }
        Map<Utf8, Map<Utf8, GenericEnumSymbol>> nestedEnumMap1 = null;
        long chunkLen0 = (decoder.readMapStart());
        if (chunkLen0 > 0) {
            nestedEnumMap1 = ((Map)(customization).getNewMapOverrideFunc().apply(fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0 .get(0), ((int) chunkLen0)));
            do {
                for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                    Utf8 key0 = (decoder.readString(null));
                    Map<Utf8, GenericEnumSymbol> nestedEnumMapValue0 = null;
                    long chunkLen1 = (decoder.readMapStart());
                    if (chunkLen1 > 0) {
                        nestedEnumMapValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, ((int) chunkLen1)));
                        do {
                            for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                                Utf8 key1 = (decoder.readString(null));
                                nestedEnumMapValue0 .put(key1, new org.apache.avro.generic.GenericData.EnumSymbol(nestedEnumMapValueMapValueSchema0, nestedEnumMapValueMapValueSchema0 .getEnumSymbols().get((decoder.readEnum()))));
                            }
                            chunkLen1 = (decoder.mapNext());
                        } while (chunkLen1 > 0);
                    } else {
                        nestedEnumMapValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, 0));
                    }
                    nestedEnumMap1 .put(key0, nestedEnumMapValue0);
                }
                chunkLen0 = (decoder.mapNext());
            } while (chunkLen0 > 0);
        } else {
            nestedEnumMap1 = ((Map)(customization).getNewMapOverrideFunc().apply(fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0 .get(0), 0));
        }
        fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0 .put(0, nestedEnumMap1);
        return fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsPromotedToUnion0;
    }

}
