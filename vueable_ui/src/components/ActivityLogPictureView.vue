<template> 


    <div>
        <div class="row card-container">
            <div class="col activityLog-card" v-for="activityLog in activityLogs" :key="activityLog.activityLogId">
                <div class="activityLog-info">
                
                         <div class="activityLog-image">
                            <img :src="require('@/assets/a01.png')" alt="ActivityLog image" class="activityLog-img" />
                        </div>

        		<div class="activityLog-name"><a :href="'#activityLog/' +  activityLog.activityLogId"  target="_blank" class="activityLog-link">{{ activityLog.activityDescription }}</a></div>
		  	        		<div class="activityLog-detail">{{ activityLog.activityDate }}</div>
	  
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
        activityLogs: Array,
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

.activityLog-picture-view {
    margin-bottom: 15px;
    /* Separate each row from the content below */
}

.activityLog-card {
    max-width: 250px;
    min-width: 250px;
    border-radius: 30px;
    padding: 0px;
    margin-bottom: 25px;
    /* Separate each card */
}

.activityLog-image {
	width: 250px;
	height: 200px;
	border-radius: 4px;
}

.activityLog-info {
    margin-top: 0px;
}

.activityLog-name {
    font-weight: bold;
    font-size: 16px;
    margin-bottom: 2px;
    line-height: 1.2;
}

.activityLog-details p {
    margin-top: 0px;
    text-align: left;
}

.activityLog-link {
    display: inline;
    margin-top: 5px;
    color: #1890ff;
}

.activityLog-image {
	height: 200px;

}

.activityLog-img {
  width: 250px;
  height: 200px;
  object-fit: cover;
  border-radius: 15px;
}

</style>
  
