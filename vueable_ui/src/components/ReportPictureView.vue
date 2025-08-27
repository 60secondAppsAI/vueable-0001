<template> 


    <div>
        <div class="row card-container">
            <div class="col report-card" v-for="report in reports" :key="report.reportId">
                <div class="report-info">
                
                         <div class="report-image">
                            <img :src="require('@/assets/a01.png')" alt="Report image" class="report-img" />
                        </div>

        		<div class="report-name"><a :href="'#report/' +  report.reportId"  target="_blank" class="report-link">{{ report.reportedContentId }}</a></div>
		  	        		<div class="report-detail">{{ report.reportType }}</div>
	        		<div class="report-detail">{{ report.reportDate }}</div>
	  
                </div>
            </div>
        </div>
    </div>
</template>
  
<script>

export default {
    components: {
    },
    props: {
        reports: Array,
    },

    methods: {

    },
};
</script>
  
<style scoped>
.card-container {
    display: flex;
    column-gap: 15px;
    flex-wrap: wrap;
    margin: 5px;

}

.card {
    max-width: 230px;

}

.report-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.report-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.report-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.report-info {
    margin-top: 0px;
}

.report-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.report-details p {
    margin-top: 0px;
    text-align: left;
}

.report-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.report-image {
	height: 200px;

}

.report-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
