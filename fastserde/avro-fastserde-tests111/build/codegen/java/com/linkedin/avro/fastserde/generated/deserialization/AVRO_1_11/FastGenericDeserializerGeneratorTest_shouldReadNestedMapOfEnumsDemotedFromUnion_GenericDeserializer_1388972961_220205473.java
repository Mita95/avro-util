
package com.linkedin.avro.fastserde.generated.deserialization.AVRO_1_11;

import java.io.IOException;
import java.util.Map;
import com.linkedin.avro.fastserde.FastDeserializer;
import com.linkedin.avro.fastserde.customized.DatumReaderCustomization;
import org.apache.avro.AvroTypeException;
import org.apache.avro.Schema;
import org.apache.avro.generic.GenericEnumSymbol;
import org.apache.avro.generic.IndexedRecord;
import org.apache.avro.io.Decoder;
import org.apache.avro.util.Utf8;

public class FastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion_GenericDeserializer_1388972961_220205473
    implements FastDeserializer<IndexedRecord>
{

    private final Schema readerSchema;
    private final Schema nestedEnumMap0;
    private final Schema nestedEnumMapOptionMapValueSchema0;
    private final Schema nestedEnumMapOptionValueMapValueSchema0;

    public FastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion_GenericDeserializer_1388972961_220205473(Schema readerSchema) {
        this.readerSchema = readerSchema;
        this.nestedEnumMap0 = readerSchema.getField("nestedEnumMap").schema();
        this.nestedEnumMapOptionMapValueSchema0 = nestedEnumMap0 .getValueType();
        this.nestedEnumMapOptionValueMapValueSchema0 = nestedEnumMapOptionMapValueSchema0 .getValueType();
    }

    public IndexedRecord deserialize(IndexedRecord reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        return deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0((reuse), (decoder), (customization));
    }

    public IndexedRecord deserializeFastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0(Object reuse, Decoder decoder, DatumReaderCustomization customization)
        throws IOException
    {
        IndexedRecord fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0;
        if ((((reuse)!= null)&&((reuse) instanceof IndexedRecord))&&(((IndexedRecord)(reuse)).getSchema() == readerSchema)) {
            fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0 = ((IndexedRecord)(reuse));
        } else {
            fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0 = new org.apache.avro.generic.GenericData.Record(readerSchema);
        }
        int unionIndex0 = (decoder.readIndex());
        if (unionIndex0 == 0) {
            throw new AvroTypeException("Found \"null\", expecting {\"type\":\"map\",\"values\":{\"type\":\"map\",\"values\":{\"type\":\"enum\",\"name\":\"testEnum\",\"namespace\":\"com.linkedin.avro.fastserde.generated.avro\",\"doc\":\"\",\"symbols\":[\"A\",\"B\",\"C\"]}}}");
        } else {
            if (unionIndex0 == 1) {
                Map<Utf8, Map<Utf8, GenericEnumSymbol>> nestedEnumMapOption0 = null;
                long chunkLen0 = (decoder.readMapStart());
                if (chunkLen0 > 0) {
                    nestedEnumMapOption0 = ((Map)(customization).getNewMapOverrideFunc().apply(fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0 .get(0), ((int) chunkLen0)));
                    do {
                        for (int counter0 = 0; (counter0 <chunkLen0); counter0 ++) {
                            Utf8 key0 = (decoder.readString(null));
                            Map<Utf8, GenericEnumSymbol> nestedEnumMapOptionValue0 = null;
                            long chunkLen1 = (decoder.readMapStart());
                            if (chunkLen1 > 0) {
                                nestedEnumMapOptionValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, ((int) chunkLen1)));
                                do {
                                    for (int counter1 = 0; (counter1 <chunkLen1); counter1 ++) {
                                        Utf8 key1 = (decoder.readString(null));
                                        nestedEnumMapOptionValue0 .put(key1, new org.apache.avro.generic.GenericData.EnumSymbol(nestedEnumMapOptionValueMapValueSchema0, nestedEnumMapOptionValueMapValueSchema0 .getEnumSymbols().get((decoder.readEnum()))));
                                    }
                                    chunkLen1 = (decoder.mapNext());
                                } while (chunkLen1 > 0);
                            } else {
                                nestedEnumMapOptionValue0 = ((Map)(customization).getNewMapOverrideFunc().apply(null, 0));
                            }
                            nestedEnumMapOption0 .put(key0, nestedEnumMapOptionValue0);
                        }
                        chunkLen0 = (decoder.mapNext());
                    } while (chunkLen0 > 0);
                } else {
                    nestedEnumMapOption0 = ((Map)(customization).getNewMapOverrideFunc().apply(fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0 .get(0), 0));
                }
                fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0 .put(0, nestedEnumMapOption0);
            } else {
                throw new RuntimeException(("Illegal union index for 'nestedEnumMap': "+ unionIndex0));
            }
        }
        return fastGenericDeserializerGeneratorTest_shouldReadNestedMapOfEnumsDemotedFromUnion0;
    }

}
